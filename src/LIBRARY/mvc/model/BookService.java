package LIBRARY.mvc.model;

import java.util.ArrayList;
import java.util.List;

import LIBRARY.strategy.KeywordStrategy;
import LIBRARY.strategy.SearchStrategy;

// Class BookService: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.

public class BookService {
	private LibraryDatabase database;
	private SearchStrategy searchStrategy;
	private ReservationService reservationService;

	public BookService(LibraryDatabase database) {
		super();
		this.database = database;
		this.searchStrategy = new KeywordStrategy();
	}

	// Them sach vao he thong
	public boolean addBook(Book book) {

		// Neu book bi null thi khong the them duoc
		if (book == null) {
			return false;
		}

		// Kiem tra ma sach:
		// - khong duoc null
		// - khong duoc rong
		// - khong duoc chi toan khoang trang
		if (book.getIdBook() == null || book.getIdBook().trim().equals("")) {
			return false;
		}

		// Neu du lieu hop le thi goi xuong database de them sach
		// database.addBook(book) se tu kiem tra trung ma sach hay khong
		return database.addBook(book);
	}

	// Xoa sach theo ma sach
	public boolean removeBook(String id) {

		// Ma sach khong duoc null, rong hoac chi gom khoang trang
		if (id == null || id.trim().equals("")) {
			return false;
		}
		// Neu ma sach hop le thi goi xuong database de xoa
		// database.removeBook(id) se tu kiem tra sach co ton tai hay khong va co dang
		// duoc muon hay khong
		return database.removeBook(id);
	}

	public void setSearchStrategy(SearchStrategy searchStrategy) {
		this.searchStrategy = searchStrategy;
	}

	public void setReservationService(ReservationService reservationService) {
		this.reservationService = reservationService;
	}

	// Tim doi tuong theo khoa/id/thong tin dau vao; khong thay thi tra ve null.

	public List<Book> findBook(String keyword) {
		if (searchStrategy == null) {
			return new ArrayList<Book>();
		}
		return searchStrategy.search(database.getBooks(), keyword);
	}

	public Book findBookById(String id) {
		// TODO Auto-generated method stub
		return database.findBookById(id);
	}

}
