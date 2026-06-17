package LIBRARY.mvc.model;

import LIBRARY.strategy.FineStrategy;
import LIBRARY.util.DateUtil;

import java.util.Date;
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
	// Strategy + MVC:
		// Tinh tien phat tam tinh cho sach chua tra den mot ngay cu the, thuong la ngay hien tai.
		// Chuc nang nay phuc vu nut "Lam moi" o man hinh Tra sach: nguoi dung co the thay tien phat
		// cua sach qua han ma chua can bam Tra sach.
		// Neu sach da tra roi thi method tra ve fineAmount da luu truoc do, vi day la tien phat chinh thuc.
		// Neu actualDate chua vuot qua dueDate thi sach chua qua han, tien phat bang 0.
		// Neu qua han, method tinh so ngay tre bang DateUtil roi uy quyen cong thuc tinh tien cho FineStrategy.
		public double calculateFine(BorrowHistory history, Date actualDate) {
			if (strategy == null || history == null || actualDate == null) {
				return 0;
			}
			if (history.isReturned()) {
				return history.getFineAmount();
			}
			if (!DateUtil.isAfter(actualDate, history.getDueDate())) {
				return 0;
			}
			long overdueDays = DateUtil.daysBetween(history.getDueDate(), actualDate);
			double fine = strategy.calculateFine(overdueDays);
			double bookPrice = history.getBook() == null ? 0 : history.getBook().getPrice();
			if (bookPrice > 0 && fine >= bookPrice) {
				return bookPrice;
			}
			return fine;
		}

		// MVC Model:
		// Cap nhat cot "Tien phat" tren bang Tra sach ma khong lam thay doi trang thai tra sach.
		// Method chi xu ly cac BorrowHistory cua dung customer va sach chua tra.
		// Ket qua tinh tam thoi duoc luu vao history.fineAmount de MainView co the hien thi lai bang.
		// Method khong set late, returned, finePaid hay violation; cac trang thai chinh thuc do chi duoc cap nhat
		// khi nguoi dung bam Tra sach hoac Thanh toan phat.
		public void refreshFinePreview(Customer customer, Date actualDate) {
			List<BorrowHistory> histories = database.getHistories();
			for (int i = 0; i < histories.size(); i++) {
				BorrowHistory history = histories.get(i);
				if (history.getCustomer() == customer && !history.isReturned()) {
					history.setFineAmount(calculateFine(history, actualDate));
				}
			}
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
