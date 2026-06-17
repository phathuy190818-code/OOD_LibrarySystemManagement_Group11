package LIBRARY.observer;

import LIBRARY.mvc.model.Customer;

/**
 * Class CustomerNotificationObserver: Thanh phan Observer: gui va nhan thong bao khi trang thai thay doi.
 */
public class CustomerNotificationObserver implements NotificationObserver {
	/**
	 * Xu ly thong bao cho nguoi dung theo Observer pattern.
	 */
	@Override
	public void onNotification(Customer customer, String message) {
		// Observer mac dinh khong in console; giao dien Swing se dang ky observer rieng de hien thi thong bao.
	}
}
