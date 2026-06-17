package LIBRARY.decorator;

import LIBRARY.mvc.model.BookDetail;
import LIBRARY.mvc.model.BookDetailService;

/**
 * Class OutOfStockDecorator: Thanh phan Decorator: boc them hanh vi ma khong sua class goc.
 */
public class OutOfStockDecorator extends BookDetailDecorator {
	/**
	 * Constructor khoi tao doi tuong OutOfStockDecorator va gan cac phu thuoc/du lieu ban dau.
	 */
	public OutOfStockDecorator(BookDetailService service) {
		super(service);
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	@Override
	public BookDetail getBookDetail(String bookId) {
		BookDetail book = super.getBookDetail(bookId);
		if (book == null) {
			return null;
		}
		return book;
	}
}
