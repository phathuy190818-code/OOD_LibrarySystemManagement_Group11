package LIBRARY.decorator;

import LIBRARY.mvc.model.BookDetail;
import LIBRARY.mvc.model.BookDetailService;

/**
 * Class BookDetailDecorator: Thanh phan Decorator: boc them hanh vi ma khong sua class goc.
 */
public abstract class BookDetailDecorator implements BookDetailService {
	protected BookDetailService service;

	/**
	 * Constructor khoi tao doi tuong BookDetailDecorator va gan cac phu thuoc/du lieu ban dau.
	 */
	public BookDetailDecorator(BookDetailService service) {
		this.service = service;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	@Override
	public BookDetail getBookDetail(String bookId) {
		return service.getBookDetail(bookId);
	}
}
