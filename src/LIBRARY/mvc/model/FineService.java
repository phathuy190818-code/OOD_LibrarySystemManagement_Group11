package LIBRARY.mvc.model;

import LIBRARY.strategy.FineStrategy;

import java.util.List;

/**
 * Class FineService: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class FineService {
	private LibraryDatabase database;
	private FineStrategy strategy;

	/**
	 * Constructor khoi tao doi tuong FineService va gan cac phu thuoc/du lieu ban dau.
	 */
	public FineService(LibraryDatabase database, FineStrategy strategy) {
		this.database = database;
		this.strategy = strategy;
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setStrategy(FineStrategy strategy) {
		this.strategy = strategy;
	}

	/**
	 * Xu ly thanh toan/tien phat lien quan den viec tra sach tre.
	 */
	public double calculateFine(BorrowHistory history) {
		if (strategy == null) {
			return 0;
		}
		return strategy.calculateFine(history);
	}

	// Tinh tong tien phat cua cac lan tra tre chua thanh toan.
	public double getTotalFine(Customer customer) {
		double total = 0;
		List<BorrowHistory> violations = database.getViolationHistories(customer);
		for (int i = 0; i < violations.size(); i++) {
			total += calculateFine(violations.get(i));
		}
		return total;
	}

	// Danh dau da thanh toan va bo co vi pham cua khach.
	public void markPaid(Customer customer) {
		List<BorrowHistory> violations = database.getViolationHistories(customer);
		for (int i = 0; i < violations.size(); i++) {
			violations.get(i).setFinePaid(true);
		}
		customer.setViolation(false);
	}

	// Danh dau thanh toan that bai de khach van con trang thai vi pham.
	public void markFailed(Customer customer) {
		List<BorrowHistory> violations = database.getViolationHistories(customer);
		for (int i = 0; i < violations.size(); i++) {
			violations.get(i).setPaymentFailed(true);
		}
	}
}
