package LIBRARY.strategy;

import LIBRARY.factory.*;
import LIBRARY.mvc.model.*;

/**
 * Class FineStrategy: Thanh phan Strategy: tach thuat toan de co the thay doi hanh vi linh hoat.
 */
public class FineStrategy {
	// So tien phat cho moi ngay tra tre.
	private double finePerDay;

	/**
	 * Constructor khoi tao doi tuong FineStrategy va gan cac phu thuoc/du lieu ban dau.
	 */
	public FineStrategy(double finePerDay) {
		super();
		this.finePerDay = finePerDay;
	}

	/**
	 * Xu ly thanh toan/tien phat lien quan den viec tra sach tre.
	 */
	public double calculateFine(long overdueDays) {
		// Khong tre han thi khong bi phat.
		if (overdueDays <= 0) {
			return 0;
		}
		// Tien phat = so ngay tre * tien phat moi ngay.
		return overdueDays * finePerDay;
	}

	// Tinh tien phat theo lich su muon va gioi han toi da bang gia sach neu co gia.
	public double calculateFine(BorrowHistory history) {
		// Neu lich su hoac sach null thi khong tinh duoc tien phat.
		if (history == null || history.getBook() == null) {
			return 0;
		}
		double fine = calculateFine(history.getOverdueDays());
		double bookPrice = history.getBook().getPrice();
		// Neu tien phat lon hon gia sach thi gioi han toi da bang gia sach.
		if (bookPrice > 0 && fine >= bookPrice) {
			return bookPrice;
		}
		return fine;
	}
}
