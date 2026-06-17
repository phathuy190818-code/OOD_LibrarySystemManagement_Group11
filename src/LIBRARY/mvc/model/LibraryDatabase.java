package LIBRARY.mvc.model;

import java.util.*;

import LIBRARY.util.DateUtil;

/**
 * Class LibraryDatabase: Model/Service trong mo hinh MVC: luu du lieu va xu ly
 * nghiep vu thu vien.
 */
public class LibraryDatabase {
	private List<Book> books = new ArrayList<Book>();
	private List<BookDetail> bookDetails = new ArrayList<BookDetail>();
	private List<Customer> customers = new ArrayList<Customer>();
	private List<Librarian> librarians = new ArrayList<Librarian>();
	private List<BorrowHistory> histories = new ArrayList<BorrowHistory>();
	private List<Reservation> reservations = new ArrayList<Reservation>();
	private Queue<Customer> queue = new LinkedList<Customer>();

	/**
	 * Constructor khoi tao doi tuong LibraryDatabase va gan cac phu thuoc/du lieu
	 * ban dau.
	 */
	public LibraryDatabase() {
		super();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public List<Book> getBooks() {
		return books;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public List<BookDetail> getBookDetails() {
		return bookDetails;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public List<Customer> getCustomers() {
		return customers;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public List<Librarian> getLibrarians() {
		return librarians;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public List<BorrowHistory> getHistories() {
		return histories;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public List<Reservation> getReservations() {
		return reservations;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public Queue<Customer> getQueue() {
		return queue;
	}

	// Them sach vao danh sach sach trong he thong
	public boolean addBook(Book book) {

		// Duyet tung cuon sach trong danh sach hien tai de kiem tra xem ma sach da ton
		// tai hay chua
		for (int i = 0; i < books.size(); i++) {

			// Lay tung sach ra de so sanh ma sach
			if (books.get(i).getIdBook().equalsIgnoreCase(book.getIdBook())) {

				// Neu trung ma sach thi khong duoc them nua vi ma sach phai la duy nhat
				return false;
			}
		}

		// Neu duyet het danh sach ma khong trung ma thi them sach moi vao cuoi danh
		// sach
		books.add(book);
		return true;
	}

	// Xoa sach theo ma sach.
	public boolean removeBook(String id) {

		// Duyet tung sach trong danh sach de tim sach co ma can xoa
		for (int i = 0; i < books.size(); i++) {

			Book book = books.get(i);

			// Neu tim thay sach co ma trung voi ma can xoa
			if (book.getIdBook().equalsIgnoreCase(id)) {

				// Neu sach dang duoc muon thi khong duoc xoa vi nhu vay se lam sai du lieu muon
				// tra
				if (book.isStatus() == false) {
					return false;
				}

				// Neu sach con trong thu vien thi xoa sach khoi danh sach
				books.remove(i);
				return true;
			}
		}

		// Neu duyet het danh sach ma khong tim thay sach can xoa thi tra ve false
		return false;
	}

	/**
	 * Them du lieu hoac doi tuong moi vao danh sach/bo quan ly.
	 */
	public boolean addBookDetail(BookDetail detail) {
		if (detail == null || detail.getId() == null || detail.getId().equals("")) {
			return false;
		}
		for (int i = 0; i < bookDetails.size(); i++) {
			if (bookDetails.get(i).getId().equalsIgnoreCase(detail.getId())) {
				return false;
			}
		}
		bookDetails.add(detail);
		return true;
	}

//them khach hang
	public boolean addCustomer(Customer customer) {
		if (customer == null || findCustomerById(customer.getId()) != null) {
			return false;
		}
		customers.add(customer);
		return true;
	}

	/**
	 * Tim doi tuong theo khoa/id/thong tin dau vao; khong thay thi tra ve null.
	 */
	public Customer findCustomerById(String id) {
		if (id == null) {
			return null;
		}
		for (int i = 0; i < customers.size(); i++) {
			Customer customer = customers.get(i);
			if (customer.getId().equalsIgnoreCase(id)) {
				return customer;
			}
		}
		return null;
	}

	/**
	 * Tim doi tuong theo khoa/id/thong tin dau vao; khong thay thi tra ve null.
	 */
	public Customer findCustomerByEmail(String email) {
		if (email == null) {
			return null;
		}
		for (int i = 0; i < customers.size(); i++) {
			Customer customer = customers.get(i);
			if (customer.getEmail() != null && customer.getEmail().equalsIgnoreCase(email)) {
				return customer;
			}
		}
		return null;
	}

	/**
	 * Tim doi tuong theo khoa/id/thong tin dau vao; khong thay thi tra ve null.
	 */
	public Customer findCustomerByPhoneNumber(String phoneNumber) {
		if (phoneNumber == null) {
			return null;
		}
		for (int i = 0; i < customers.size(); i++) {
			Customer customer = customers.get(i);
			if (customer.getPhoneNumber() != null && customer.getPhoneNumber().equals(phoneNumber)) {
				return customer;
			}
		}
		return null;
	}

//them thu thu
	public boolean addLibrarian(Librarian librarian) {
		if (librarian == null || findLibrarianById(librarian.getId()) != null) {
			return false;
		}
		librarians.add(librarian);
		return true;
	}

	/**
	 * Tim doi tuong theo khoa/id/thong tin dau vao; khong thay thi tra ve null.
	 */
	public Librarian findLibrarianById(String id) {
		if (id == null) {
			return null;
		}
		for (int i = 0; i < librarians.size(); i++) {
			Librarian librarian = librarians.get(i);
			if (librarian.getId().equalsIgnoreCase(id)) {
				return librarian;
			}
		}
		return null;
	}

	/**
	 * Tim doi tuong theo khoa/id/thong tin dau vao; khong thay thi tra ve null.
	 */
	public Librarian findLibrarianByEmail(String email) {
		if (email == null) {
			return null;
		}
		for (int i = 0; i < librarians.size(); i++) {
			Librarian librarian = librarians.get(i);
			if (librarian.getEmail() != null && librarian.getEmail().equalsIgnoreCase(email)) {
				return librarian;
			}
		}
		return null;
	}

	/**
	 * Tim doi tuong theo khoa/id/thong tin dau vao; khong thay thi tra ve null.
	 */
	public Librarian findLibrarianByPhoneNumber(String phoneNumber) {
		if (phoneNumber == null) {
			return null;
		}
		for (int i = 0; i < librarians.size(); i++) {
			Librarian librarian = librarians.get(i);
			if (librarian.getPhoneNumber() != null && librarian.getPhoneNumber().equals(phoneNumber)) {
				return librarian;
			}
		}
		return null;
	}

	/**
	 * Tim doi tuong theo khoa/id/thong tin dau vao; khong thay thi tra ve null.
	 */
	public Book findBookById(String id) {
		if (id == null) {
			return null;
		}
		for (int i = 0; i < books.size(); i++) {
			Book book = books.get(i);
			if (book.getIdBook().equalsIgnoreCase(id)) {
				return book;
			}
		}
		return null;
	}

	/**
	 * Tim doi tuong theo khoa/id/thong tin dau vao; khong thay thi tra ve null.
	 */
	public BookDetail findBookDetailById(String id) {
		if (id == null) {
			return null;
		}
		for (int i = 0; i < bookDetails.size(); i++) {
			BookDetail detail = bookDetails.get(i);
			if (detail.getId().equalsIgnoreCase(id)) {
				return detail;
			}
		}
		return null;
	}

//them lich su muon
	public void addHistory(BorrowHistory history) {
		histories.add(history);
	}

	// Lay cac lich su tra tre chua thanh toan phat cua mot khach hang.
	public List<BorrowHistory> getViolationHistories(Customer customer) {
		List<BorrowHistory> result = new ArrayList<BorrowHistory>();
		for (int i = 0; i < histories.size(); i++) {
			BorrowHistory history = histories.get(i);
			if (history.getCustomer() == customer && history.isViolationRecord()) {
				result.add(history);
			}
		}
		return result;
	}

	// Lay cac sach sap den han de gui thong bao truoc so ngay cau hinh.
	public List<BorrowHistory> getDueSoonRecords(Date date, int daysBeforeDue) {
		List<BorrowHistory> result = new ArrayList<BorrowHistory>();
		if (date == null) {
			return result;
		}
		Date maxDueDate = DateUtil.addDays(date, daysBeforeDue);
		for (int i = 0; i < histories.size(); i++) {
			BorrowHistory history = histories.get(i);
			Date dueDate = history.getDueDate();
			if (!history.isReturned() && DateUtil.isAfter(dueDate, date) && !DateUtil.isAfter(dueDate, maxDueDate)) {
				result.add(history);
			}
		}
		return result;
	}

	// Lay cac sach den han dung ngay hien tai de gui thong bao rieng.
	public List<BorrowHistory> getDueTodayRecords(Date date) {
		List<BorrowHistory> result = new ArrayList<BorrowHistory>();
		if (date == null) {
			return result;
		}
		for (int i = 0; i < histories.size(); i++) {
			BorrowHistory history = histories.get(i);
			Date dueDate = history.getDueDate();
			if (!history.isReturned() && DateUtil.isSameDay(dueDate, date)) {
				result.add(history);
			}
		}
		return result;
	}

//them don dat giu cho
	public void addReservation(Reservation reservation) {
		reservations.add(reservation);
	}

//them khach hang vao hang cho dat giu cho
	public void addQueue(Customer customer) {
		queue.add(customer);
	}

}
