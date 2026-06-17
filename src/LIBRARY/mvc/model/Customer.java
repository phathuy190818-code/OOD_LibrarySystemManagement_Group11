package LIBRARY.mvc.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Class Customer: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class Customer extends User {
	private boolean violation;
	private List<Book> borrowedBooks = new ArrayList<Book>();

	/**
	 * Constructor khoi tao doi tuong Customer va gan cac phu thuoc/du lieu ban dau.
	 */
	public Customer(String id, String name, boolean violation) {
		super(id, name);
		this.violation = violation;
	}

	/**
	 * Constructor khoi tao doi tuong Customer va gan cac phu thuoc/du lieu ban dau.
	 */
	public Customer(String id, String name, String email, String password, boolean violation) {
		super(id, name, email, password);
		this.violation = violation;
	}

	/**
	 * Constructor khoi tao doi tuong Customer va gan cac phu thuoc/du lieu ban dau.
	 */
	public Customer(String id, String name, String email, String phoneNumber, String password, boolean violation) {
		super(id, name, email, phoneNumber, password);
		this.violation = violation;
	}

	/**
	 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
	 */
	public boolean isViolation() {
		return violation;
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setViolation(boolean violation) {
		this.violation = violation;
	}

	// Them sach vao danh sach dang muon cua khach hang.
	public void addBorrowedBook(Book book) {
		if (book != null && !borrowedBooks.contains(book)) {
			borrowedBooks.add(book);
		}
	}

	// Khi tra sach thi xoa khoi danh sach dang muon.
	public void removeBorrowedBook(Book book) {
		if (book != null) {
			borrowedBooks.remove(book);
		}
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public int getBorrowedBookCount() {
		return borrowedBooks.size();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public List<Book> getBorrowedBooks() {
		return Collections.unmodifiableList(borrowedBooks);
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	@Override
	public String toString() {
		return "id=" + id + ", name=" + name + ", email=" + email + ", phoneNumber=" + phoneNumber + ", violation="
				+ violation + ", borrowedBooks=" + borrowedBooks.size();
	}

}
