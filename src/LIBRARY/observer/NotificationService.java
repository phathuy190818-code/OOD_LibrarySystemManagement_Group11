package LIBRARY.observer;

import LIBRARY.mvc.model.Customer;

import java.util.ArrayList;
import java.util.List;

/**
 * Class NotificationService: Thanh phan Observer: gui va nhan thong bao khi trang thai thay doi.
 */
public class NotificationService {
	private List<NotificationObserver> observers = new ArrayList<NotificationObserver>();

	/**
	 * Them du lieu hoac doi tuong moi vao danh sach/bo quan ly.
	 */
	public void addObserver(NotificationObserver observer) {
		if (observer != null) {
			observers.add(observer);
		}
	}

	/**
	 * Xoa du lieu khoi danh sach neu thoa dieu kien nghiep vu.
	 */
	public void removeObserver(NotificationObserver observer) {
		observers.remove(observer);
	}

	// Subject gui thong bao den tat ca observer da dang ky.
	public void notifyCustomer(Customer customer, String message) {
		for (int i = 0; i < observers.size(); i++) {
			observers.get(i).onNotification(customer, message);
		}
	}
}
