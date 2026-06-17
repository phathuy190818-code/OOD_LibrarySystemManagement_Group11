package LIBRARY.mvc.model;

import LIBRARY.decorator.InvertValidationDecorator;
import LIBRARY.observer.NotificationService;
import LIBRARY.strategy.BookStatusValidate;
import LIBRARY.strategy.CustomerViolationValidation;
import LIBRARY.strategy.ICheckValidationStrategy;
import LIBRARY.util.DateUtil;

import java.util.ArrayList;
import java.util.List;

public class ReservationService {
	private LibraryDatabase database;
	private NotificationService notificationService;
	private List<ICheckValidationStrategy> validators = new ArrayList<ICheckValidationStrategy>();


	public ReservationService(LibraryDatabase database, NotificationService notificationService) {
		this.database = database;
		this.notificationService = notificationService;
		//them chien luoc kiem tra hien tai
		validators.add(new CustomerViolationValidation()); //true neu kh vi pham, false neu KH vi pham 
		validators.add(new InvertValidationDecorator(new BookStatusValidate())); //true neu het sach, false neu con sach
	}

	//them chien luoc kiem tra neu muon mo rong sau nay
	public void addValidator(ICheckValidationStrategy validator) {
		this.validators.add(validator);
	}

	// tien hanh xu ly dat cho
	public boolean reserveAvailableBook(Book book, Customer customer) {
		// kiem tra tung chien luoc trong danh sach
		for (int i = 0; i < validators.size(); i++) {
			if (!validators.get(i).validate(book, customer)) {
				return false; // neu 1 trong cac chien luoc tra ve false -> kh cho dat giu cho(return false)
			}
		}

		// tao va luu lich su phieu giu cho
		Reservation reservation = new Reservation(createReservationId(), book, customer, DateUtil.today());
		database.addReservation(reservation);
		database.addQueue(customer);
		//thong bao da dat cho thanh cong
		notificationService.notifyCustomer(customer,
				"Dat truoc thanh cong! Ma giu cho: " + reservation.getReservationID());
		return true;
	}

	// Thong bao cho khach dang dat cho khi sach duoc tra ve va da san sang.
	public void notifyAvailableReservedBook(Book book) {
		if (book == null || !book.isStatus()) {
			return;
		}
		for (int i = 0; i < database.getReservations().size(); i++) {
			Reservation reservation = database.getReservations().get(i);
			if (reservation.isActive()
					&& reservation.getBook().getIdBook().equalsIgnoreCase(book.getIdBook())) {
				notificationService.notifyCustomer(reservation.getCustomer(),
						"Sach ban dat truoc da co san: " + book.getTitle());
			}
		}
	}

	
	private String createReservationId() {
		//lay so thu tu = kich co hien tai cua list phieu giu cho
		int nextNumber = database.getReservations().size() + 1;
		
		String reservationId = formatReservationId(nextNumber); // gan "GC(Nextnumber)" cho reservationId 
		while (isReservationIdExists(reservationId)) {
			nextNumber++; 
			reservationId = formatReservationId(nextNumber);
			// neu so nay da ton tai thi tang them 1 roi gan lai cho reservationId
		}
		return reservationId;
	}

	
	private String formatReservationId(int number) {
		// 0: chem so 0 thay the neu kh du, 3d: so nguyen do rong toi thieu 3 ki tu
		return String.format("GC%03d", number); // tra ve gia tri GC... (VD GC001, GC002,..)
	}

	
	private boolean isReservationIdExists(String reservationId) {
		for (int i = 0; i < database.getReservations().size(); i++) {
			Reservation reservation = database.getReservations().get(i);
			if (reservation.getReservationID().equalsIgnoreCase(reservationId)) {
				return true;
			}
		}
		return false;
	}
}
