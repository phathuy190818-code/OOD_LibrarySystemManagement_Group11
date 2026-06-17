package LIBRARY.mvc.model;

import LIBRARY.factory.*;
import LIBRARY.strategy.*;

/**
 * Class User: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public abstract class User {
	protected String id;
	protected String name;
	protected String email;
	protected String phoneNumber;
	protected String password;

	/**
	 * Constructor khoi tao doi tuong User va gan cac phu thuoc/du lieu ban dau.
	 */
	public User(String id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	/**
	 * Constructor khoi tao doi tuong User va gan cac phu thuoc/du lieu ban dau.
	 */
	public User(String id, String name, String email, String password) {
		this(id, name);
		this.email = email;
		this.password = password;
	}

	/**
	 * Constructor khoi tao doi tuong User va gan cac phu thuoc/du lieu ban dau.
	 */
	public User(String id, String name, String email, String phoneNumber, String password) {
		this(id, name, email, password);
		this.phoneNumber = phoneNumber;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getId() {
		return id;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getName() {
		return name;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getPhoneNumber() {
		return phoneNumber;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getPassword() {
		return password;
	}

}
