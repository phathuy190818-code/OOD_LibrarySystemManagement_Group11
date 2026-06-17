package LIBRARY.mvc.model;

import LIBRARY.factory.*;
import LIBRARY.strategy.*;

/**
 * Class AuthService: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class AuthService {
	// Database hien tai luu danh sach Customer, Librarian, Sach va lich su muon trong bo nho.
	private LibraryDatabase database;

	/**
	 * Constructor khoi tao doi tuong AuthService va gan cac phu thuoc/du lieu ban dau.
	 */
	public AuthService(LibraryDatabase database) {
		super();
		this.database = database;
	}

	/**
	 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
	 */
	public boolean isEmailExists(String email) {
		// Kiem tra email da ton tai trong ca danh sach Customer va Librarian.
		return database.findCustomerByEmail(email) != null || database.findLibrarianByEmail(email) != null;
	}

	/**
	 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
	 */
	public boolean isPhoneNumberExists(String phoneNumber) {
		// Kiem tra so dien thoai da ton tai trong ca danh sach Customer va Librarian.
		return database.findCustomerByPhoneNumber(phoneNumber) != null
				|| database.findLibrarianByPhoneNumber(phoneNumber) != null;
	}

	/**
	 * Xu ly dang ki tai khoan va kiem tra dieu kien hop le.
	 */
	public boolean register(User user) {
		// Dang ki mac dinh bang email.
		return registerByEmail(user);
	}

	/**
	 * Xu ly dang ki tai khoan va kiem tra dieu kien hop le.
	 */
	public boolean registerByEmail(User user) {
		// Khong cho dang ki neu user null, email rong, hoac mat khau rong.
		if (user == null || isBlank(user.getEmail()) || isBlank(user.getPassword())) {
			return false;
		}
		// Khong cho dang ki neu email da duoc su dung.
		if (isEmailExists(user.getEmail())) {
			return false;
		}
		// Hop le thi them vao database theo dung vai tro.
		return addUser(user);
	}

	/**
	 * Xu ly dang ki tai khoan va kiem tra dieu kien hop le.
	 */
	public boolean registerByPhone(User user) {
		// Dang ki bang phone yeu cau so dien thoai hop le va mat khau khong rong.
		if (user == null || !isValidPhoneNumber(user.getPhoneNumber()) || isBlank(user.getPassword())) {
			return false;
		}
		// Khong cho dang ki neu so dien thoai da ton tai.
		if (isPhoneNumberExists(user.getPhoneNumber())) {
			return false;
		}
		// Hop le thi them vao database theo dung vai tro.
		return addUser(user);
	}

	/**
	 * Xu ly dang nhap, chon dung cach dang nhap va kiem tra mat khau.
	 */
	public User login(String email, String password) {
		// Dang nhap mac dinh bang email.
		return loginByEmail(email, password);
	}

	/**
	 * Xu ly dang nhap, chon dung cach dang nhap va kiem tra mat khau.
	 */
	public User loginByEmail(String email, String password) {
		// Neu email hoac mat khau rong thi dang nhap that bai.
		if (isBlank(email) || isBlank(password)) {
			return null;
		}
		// Tim trong danh sach Customer truoc.
		Customer customer = database.findCustomerByEmail(email);
		if (customer != null && password.equals(customer.getPassword())) {
			return customer;
		}
		// Neu khong co Customer thi tim tiep trong danh sach Librarian.
		Librarian librarian = database.findLibrarianByEmail(email);
		if (librarian != null && password.equals(librarian.getPassword())) {
			return librarian;
		}
		return null;
	}

	/**
	 * Xu ly dang nhap, chon dung cach dang nhap va kiem tra mat khau.
	 */
	public User loginByPhone(String phoneNumber, String password) {
		// So dien thoai phai hop le va mat khau khong duoc rong.
		if (!isValidPhoneNumber(phoneNumber) || isBlank(password)) {
			return null;
		}
		// Tim Customer bang so dien thoai.
		Customer customer = database.findCustomerByPhoneNumber(phoneNumber);
		if (customer != null && password.equals(customer.getPassword())) {
			return customer;
		}
		// Neu khong co Customer thi tim Librarian bang so dien thoai.
		Librarian librarian = database.findLibrarianByPhoneNumber(phoneNumber);
		if (librarian != null && password.equals(librarian.getPassword())) {
			return librarian;
		}
		return null;
	}

	/**
	 * Them du lieu hoac doi tuong moi vao danh sach/bo quan ly.
	 */
	private boolean addUser(User user) {
		// AuthService phan loai User de luu dung danh sach theo vai tro.
		if (user instanceof Librarian) {
			return database.addLibrarian((Librarian) user);
		}
		if (user instanceof Customer) {
			return database.addCustomer((Customer) user);
		}
		return false;
	}

	/**
	 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
	 */
	private boolean isBlank(String value) {
		return value == null || value.trim().equals("");
	}

	/**
	 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
	 */
	private boolean isValidPhoneNumber(String phoneNumber) {
		// Vi du don gian cho bai tap: so dien thoai chi gom 10 den 11 chu so.
		return phoneNumber != null && phoneNumber.matches("\\d{10,11}");
	}
}
