package LIBRARY.mvc.model;

import java.util.Date;

import LIBRARY.util.DateUtil;

/**
 * Class BorrowHistory: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class BorrowHistory {
	// Sach duoc muon trong lich su nay.
	private Book book;
	// Khach hang muon sach.
	private Customer customer;
	// Ngay tra thuc te.
	private Date returnDate;
	// Ngay muon sach.
	private Date borrowDate;
	// Han tra sach.
	private Date dueDate;
	private int borrowYear;
	// returned = true khi sach da duoc tra.
	private boolean returned;
	// late = true khi sach duoc tra qua han.
	private boolean late;
	// finePaid = true khi tien phat da duoc thanh toan.
	private boolean finePaid;
	// paymentFailed = true neu thanh toan tien phat bi loi.
	private boolean paymentFailed;
	// lưu trữ tiền phạt sau khi trả trễ
	private double fineAmount;

	/**
	 * Constructor khoi tao doi tuong BorrowHistory va gan cac phu thuoc/du lieu ban dau.
	 */
	public BorrowHistory(Book book, Customer customer, Date borrowDate, Date returnDate, Date dueDate) {
		super();
		// Luu thong tin muon sach: sach nao, ai muon, ngay muon, ngay tra, han tra.
		this.book = book;
		this.customer = customer;
		this.returnDate = returnDate;
		this.borrowDate = borrowDate;
		this.dueDate = dueDate;
		// Khi moi tao lich su muon thi sach chua duoc tra, chua tre han, chua co phat.
		this.returned = false;
		this.late = false;
		this.finePaid = false;
		this.paymentFailed = false;
		this.fineAmount = 0;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public Book getBook() {
		return book;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public Customer getCustomer() {
		return customer;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public Date getReturnDate() {
		return returnDate;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public Date getBorrowDate() {
		return borrowDate;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public Date getDueDate() {
		return dueDate;
	}

	/**
	 * Xu ly nghiep vu tra sach, tinh tre han/phat neu co.
	 */
	public boolean isReturned() {
		return returned;
	}

	/**
	 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
	 */
	public boolean isLate() {
		return late;
	}

	/**
	 * Xu ly thanh toan/tien phat lien quan den viec tra sach tre.
	 */
	public boolean isFinePaid() {
		return finePaid;
	}

	/**
	 * Xu ly thanh toan/tien phat lien quan den viec tra sach tre.
	 */
	public boolean isPaymentFailed() {
		return paymentFailed;
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setReturned(boolean returned) {
		this.returned = returned;
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setReturnDate(Date returnDate) {
		this.returnDate = returnDate;
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setLate(boolean late) {
		this.late = late;
	}

	// Luu trang thai da thanh toan phat de khach het bi danh dau vi pham.
	public void setFinePaid(boolean finePaid) {
		this.finePaid = finePaid;
		this.paymentFailed = false;
	}

	// Luu trang thai thanh toan that bai de co the xu ly lai sau.
	public void setPaymentFailed(boolean paymentFailed) {
		this.paymentFailed = paymentFailed;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public int getBorrowYear() {
		return borrowYear;
	}
	public double getFineAmount() {
		return fineAmount;
	}
	public void setFineAmount(double fineAmount) {
		this.fineAmount = fineAmount;
	}

	// Tinh so ngay qua han tra sach, an toan khi chua co ngay tra hoac han tra.
	public long getOverdueDays() {
		// Neu ngay tra khong sau han tra thi khong qua han.
		if (!DateUtil.isAfter(returnDate, dueDate)) {
			return 0;
		}
		// Neu ngay tra sau han tra thi tinh so ngay chenh lech.
		return DateUtil.daysBetween(dueDate, returnDate);
	}

	// Mot lich su chi tinh la vi pham khi da tra tre han va chua nop phat.
	public boolean isViolationRecord() {
		return returned && late && !finePaid;
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	@Override
	public String toString() {
		return customer.getName() + " muon sach " + book.getTitle() + " ngay tra " + DateUtil.format(returnDate)
				+ ", ngay muon=" + DateUtil.format(borrowDate) + ", han tra=" + DateUtil.format(dueDate)
				+ ", tre han=" + late + ", da nop phat=" + finePaid;
	}
}
