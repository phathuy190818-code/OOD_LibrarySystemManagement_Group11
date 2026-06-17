package LIBRARY.mvc.model;

import LIBRARY.observer.NotificationService;
import LIBRARY.util.DateUtil;

import java.util.Date;
import java.util.List;
import java.util.Queue;


public class ReservationPickUpService {
	private LibraryDatabase database;
	private List<Reservation> reservations;
	private BorrowService borrowService;
	private Queue<Customer> queue;
	private NotificationService notificationService;


	public ReservationPickUpService(LibraryDatabase database, BorrowService borrowService,
			NotificationService notificationService) {
		this.database = database;
		this.borrowService = borrowService;
		this.notificationService = notificationService;
		this.reservations = database.getReservations();
		this.queue = database.getQueue();
	}

	// Truong hop nguoi dung den nhan sach da dat cho.
	public boolean pickup(Customer customer, Book book, String reservationID, Date dueDate) {
		
		for (int i = 0; i < reservations.size(); i++) {
			Reservation reservation = reservations.get(i); // lay ra tung phieu muon trong danh sach 
			
			// tim phieu muon dua tren id phieu muon
			if (reservation.getReservationID().equalsIgnoreCase(reservationID)) {
				// tien hanh muon
				boolean borrowed = borrowService.borrowBook(book, customer, DateUtil.today(), dueDate);
				
				if (borrowed) {
					reservation.cancel(); //neu muon thanh cong se danh dau phieu muon kh con hieu luc (set active cua phieu muon la false)
					queue.remove(customer); // bo nguoi nay ra khoi hang cho dat cho
				}
				return borrowed; //tra ve true neu muon thanh cong/false neu khong muon duoc
			}
		}
		return false;
	}

	// Truong hop nguoi dung khong den nhan, thong bao nguoi tiep theo trong hang cho.
	public void cancelNoShowReservation(Book book) {
		queue.poll(); // loai nguoi duoc thong bao nhung khong den nhan khoi hang cho
		
		//truong hop khong co ai trong hang cho dat giu sach
		if (queue.isEmpty()) {
			book.setStatus(true); // set trang thai sach la con sach
			return;
		}
		
		// truong hop co nguoi trong hang cho
		if (!queue.isEmpty()) {
			Customer nextCustomer = queue.peek();
			notificationService.notifyCustomer(nextCustomer,
					"Den thu vien nhan sach trong 3 ngay ke tu " + DateUtil.format(DateUtil.today()));
		} 
	}
}
