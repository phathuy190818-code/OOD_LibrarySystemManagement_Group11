package LIBRARY.observer;

import LIBRARY.mvc.model.BorrowHistory;
import LIBRARY.mvc.model.LibraryDatabase;
import LIBRARY.util.DateUtil;

import java.util.Date;
import java.util.List;

/**
 * Class DueBookNotificationService: Thanh phan Observer: gui va nhan thong bao khi trang thai thay doi.
 */
public class DueBookNotificationService {
	private LibraryDatabase database;
	private NotificationService notificationService;

	/**
	 * Constructor khoi tao doi tuong DueBookNotificationService va gan cac phu thuoc/du lieu ban dau.
	 */
	public DueBookNotificationService(LibraryDatabase database, NotificationService notificationService) {
		this.database = database;
		this.notificationService = notificationService;
	}

	// Lay danh sach sach sap den han tra de co the hien thi hoac gui thong bao.
	public List<BorrowHistory> getDueSoonRecords(Date date, int daysBeforeDue) {
		return database.getDueSoonRecords(date, daysBeforeDue);
	}

	// Lay danh sach sach den han tra trong ngay hien tai.
	public List<BorrowHistory> getDueTodayRecords(Date date) {
		return database.getDueTodayRecords(date);
	}

	// Gui thong bao sach sap den han va sach den han tra bang Observer.
	public void notifyDueBooks(Date date, int daysBeforeDue) {
		if (notificationService == null) {
			return;
		}
		List<BorrowHistory> dueSoonRecords = getDueSoonRecords(date, daysBeforeDue);
		for (int i = 0; i < dueSoonRecords.size(); i++) {
			BorrowHistory history = dueSoonRecords.get(i);
			notificationService.notifyCustomer(history.getCustomer(),
					"Sach sap den han tra: " + history.getBook().getTitle() + ", han tra "
							+ DateUtil.format(history.getDueDate()));
		}

		List<BorrowHistory> dueTodayRecords = getDueTodayRecords(date);
		for (int i = 0; i < dueTodayRecords.size(); i++) {
			BorrowHistory history = dueTodayRecords.get(i);
			notificationService.notifyCustomer(history.getCustomer(),
					"Sach den han tra hom nay: " + history.getBook().getTitle());
		}
	}
}
