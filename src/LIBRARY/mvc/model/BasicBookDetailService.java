package LIBRARY.mvc.model;

/**
 * Class BasicBookDetailService: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class BasicBookDetailService implements BookDetailService {
	private LibraryDatabase database;

	/**
	 * Constructor khoi tao doi tuong BasicBookDetailService va gan cac phu thuoc/du lieu ban dau.
	 */
	public BasicBookDetailService(LibraryDatabase database) {
		this.database = database;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	@Override
	public BookDetail getBookDetail(String bookId) {
		return database.findBookDetailById(bookId);
	}
}
