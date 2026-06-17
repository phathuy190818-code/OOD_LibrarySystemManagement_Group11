package LIBRARY.observer;

import LIBRARY.mvc.model.Customer;

/**
 * Interface NotificationObserver: Thanh phan Observer: gui va nhan thong bao khi trang thai thay doi.
 */
public interface NotificationObserver {
	/**
	 * Khai bao hop dong/phuong thuc onNotification ma class trien khai phai dinh nghia.
	 */
	void onNotification(Customer customer, String message);
}
