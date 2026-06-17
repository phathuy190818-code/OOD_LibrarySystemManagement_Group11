package LIBRARY.mvc.model;

import LIBRARY.factory.*;
import LIBRARY.strategy.*;

/**
 * Class Librarian: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class Librarian extends User {

	/**
	 * Constructor khoi tao doi tuong Librarian va gan cac phu thuoc/du lieu ban dau.
	 */
	public Librarian(String id, String name) {
		super(id, name);

	}

	/**
	 * Constructor khoi tao doi tuong Librarian va gan cac phu thuoc/du lieu ban dau.
	 */
	public Librarian(String id, String name, String email, String password) {
		super(id, name, email, password);
	}

	/**
	 * Constructor khoi tao doi tuong Librarian va gan cac phu thuoc/du lieu ban dau.
	 */
	public Librarian(String id, String name, String email, String phoneNumber, String password) {
		super(id, name, email, phoneNumber, password);
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	public String toString() {

		return "id=" + id + ", name=" + name + ", email=" + email + ", phoneNumber=" + phoneNumber;
	}
}
