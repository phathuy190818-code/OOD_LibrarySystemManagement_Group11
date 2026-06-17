package LIBRARY.mvc.model;

/**
 * Class ReturnBookResult: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class ReturnBookResult {
	// success cho biet thao tac tra sach co thanh cong hay khong.
	private boolean success;
	// message la thong bao de hien len giao dien.
	private String message;
	// overdueDays la so ngay tra tre, bang 0 neu khong tre.
	private long overdueDays;
	// fine la tien phat, bang 0 neu khong co phat.
	private double fine;

	/**
	 * Constructor khoi tao doi tuong ReturnBookResult va gan cac phu thuoc/du lieu ban dau.
	 */
	public ReturnBookResult(boolean success, String message, long overdueDays, double fine) {
		this.success = success;
		this.message = message;
		this.overdueDays = overdueDays;
		this.fine = fine;
	}

	/**
	 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
	 */
	public boolean isSuccess() {
		return success;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public long getOverdueDays() {
		return overdueDays;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public double getFine() {
		return fine;
	}
}
