package LIBRARY.mvc.model;

import LIBRARY.strategy.FineStrategy;

import java.util.Date;
import java.util.List;

/**
 * Class ReturnBookService: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class ReturnBookService {
	// Database chua danh sach sach va lich su muon tra.
	private LibraryDatabase database;
	// FineStrategy dung de tinh tien phat khi tra sach qua han.
	private FineStrategy fineStrategy;
	// ReservationService dung de thong bao neu sach vua tra dang co nguoi dat truoc.
	private ReservationService reservationService;

	/**
	 * Constructor khoi tao doi tuong ReturnBookService va gan cac phu thuoc/du lieu ban dau.
	 */
	public ReturnBookService(LibraryDatabase database) {
		// Mac dinh tien phat la 5000 cho moi ngay tre.
		this(database, new FineStrategy(5000));
	}

	/**
	 * Constructor khoi tao doi tuong ReturnBookService va gan cac phu thuoc/du lieu ban dau.
	 */
	public ReturnBookService(LibraryDatabase database, FineStrategy fineStrategy) {
		this.database = database;
		this.fineStrategy = fineStrategy;
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setReservationService(ReservationService reservationService) {
		// Gan service dat truoc de khi sach duoc tra ve thi co the thong bao cho nguoi dat.
		this.reservationService = reservationService;
	}

	/**
	 * Xu ly nghiep vu tra sach, tinh tre han/phat neu co.
	 */
	public boolean returnBook(Book book) {
		/**
		 * Khai bao hop dong/phuong thuc returnBook ma class trien khai phai dinh nghia.
		 */
		return returnBook(book, null);
	}

	/**
	 * Xu ly nghiep vu tra sach, tinh tre han/phat neu co.
	 */
	public boolean returnBook(Book book, Date actualReturnDate) {
		// Ham nay tra ve true/false don gian, con chi tiet nam trong ReturnBookResult.
		ReturnBookResult result = returnBookWithResult(book, actualReturnDate);
		if (!result.isSuccess()) {
			return false;
		}
		return true;
	}

	/**
	 * Xu ly nghiep vu tra sach, tinh tre han/phat neu co.
	 */
	public ReturnBookResult returnBookWithResult(Book book, Date actualReturnDate) {
		if (book == null) {
			// Khong tim thay sach theo id nguoi dung nhap.
			return new ReturnBookResult(false, "Khong tim thay sach!", 0, 0);
		}

		// Duyet tat ca lich su muon de tim ban ghi cua sach nay ma chua tra.
		List<BorrowHistory> histories = database.getHistories();
		for (int i = 0; i < histories.size(); i++) {
			BorrowHistory history = histories.get(i);
			if (history.getBook().getIdBook().equalsIgnoreCase(book.getIdBook()) && history.isReturned() == false) {
				if (actualReturnDate != null) {
					// Cap nhat ngay tra thuc te.
					history.setReturnDate(actualReturnDate);
				}
				// Danh dau lich su muon nay da duoc tra.
				history.setReturned(true);
				// Sach duoc tra ve nen trang thai sach thanh co san.
				book.setStatus(true);
				// Xoa sach khoi danh sach sach dang muon cua khach hang.
				history.getCustomer().removeBorrowedBook(book);

				// Tinh so ngay tra tre dua tren ngay tra thuc te va han tra.
				long overdueDays = history.getOverdueDays();
				if (overdueDays > 0) {
					// Neu tre han, danh dau lich su bi tre va khach hang co vi pham.
					history.setLate(true);
					Customer customer = history.getCustomer();
					customer.setViolation(true);
					// Tinh tien phat bang FineStrategy.
					double fine = fineStrategy.calculateFine(history);
					// Trả quá hạn set lại dữ liệu tiền phạt
					history.setFineAmount(fine);
					// Neu sach co nguoi dat truoc thi thong bao sach da san sang.
					notifyReservedBookIfNeeded(book);
					/**
					 * Khai bao hop dong/phuong thuc ReturnBookResult ma class trien khai phai dinh nghia.
					 */
					return new ReturnBookResult(true, "Khach hang tra sach qua han!", overdueDays, fine);
				}
				// Neu khong tre han thi chi can thong bao tra sach thanh cong.
				notifyReservedBookIfNeeded(book);
				/**
				 * Khai bao hop dong/phuong thuc ReturnBookResult ma class trien khai phai dinh nghia.
				 */
				return new ReturnBookResult(true, "Tra sach thanh cong!", 0, 0);
			}
		}
		// Co sach trong database nhung khong co lich su muon chua tra tuong ung.
		return new ReturnBookResult(false, "Khong tim thay thong tin muon sach chua tra!", 0, 0);
	}

	/**
	 * Xu ly dat giu sach khi sach het hoac can xep hang cho.
	 */
	private void notifyReservedBookIfNeeded(Book book) {
		// Neu co module dat truoc sach, goi no de thong bao sach vua duoc tra.
		if (reservationService != null) {
			reservationService.notifyAvailableReservedBook(book);
		}
	}
}
