package LIBRARY.mvc.model;

import LIBRARY.adapter.PaymentGateway;

/**
 * Class Payment: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class Payment {
	private FineService fineService;
	private PaymentGateway paymentGateway;

	/**
	 * Constructor khoi tao doi tuong Payment va gan cac phu thuoc/du lieu ban dau.
	 */
	public Payment(FineService fineService, PaymentGateway paymentGateway) {
		this.fineService = fineService;
		this.paymentGateway = paymentGateway;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public double getTotalFine(Customer customer) {
		return fineService.getTotalFine(customer);
	}

	// Xac nhan thanh toan tien phat va cap nhat trang thai vi pham.
	public boolean confirmPayment(Customer customer) {
		double totalFine = getTotalFine(customer);
		boolean success = paymentGateway.pay(customer, totalFine);
		if (success) {
			fineService.markPaid(customer);
		} else {
			fineService.markFailed(customer);
		}
		return success;
	}
}
