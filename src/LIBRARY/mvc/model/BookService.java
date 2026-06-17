package LIBRARY.mvc.model;

import java.util.ArrayList;
import java.util.List;

import LIBRARY.strategy.KeywordStrategy;
import LIBRARY.strategy.SearchStrategy;

/**
 * Class BookService: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class BookService {
	private LibraryDatabase database;
	private SearchStrategy searchStrategy;
	private ReservationService reservationService;

	/**
	 * Constructor khoi tao doi tuong BookService va gan cac phu thuoc/du lieu ban dau.
	 */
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

        // Neu ma sach bi null thi khong the xoa
        if (id == null) {
            return false;
        }

        // Neu ma sach rong hoac chi co khoang trang thi khong hop le
        if (id.trim().equals("")) {
            return false;
        }

        // Neu ma sach hop le thi goi xuong database de xoa
        // database.removeBook(id) se tu kiem tra sach co ton tai hay khong va co dang duoc muon hay khong
        return database.removeBook(id);
    }
	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setSearchStrategy(SearchStrategy searchStrategy) {
		this.searchStrategy = searchStrategy;
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setReservationService(ReservationService reservationService) {
		this.reservationService = reservationService;
	}

	/**
	 * Tim doi tuong theo khoa/id/thong tin dau vao; khong thay thi tra ve null.
	 */
	public List<Book> findBook(String keyword) {
		if (searchStrategy == null) {
			return new ArrayList<Book>();
		}
		return searchStrategy.search(database.getBooks(), keyword);
	}

	/**
	 * Xu ly dat giu sach khi sach het hoac can xep hang cho.
	 */
	public boolean reserveBook(Book book, Customer customer) {
		if (reservationService == null) {
			return false;
		}
		return reservationService.reserveAvailableBook(book, customer);
	}
}
