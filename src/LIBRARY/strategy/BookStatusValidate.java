package LIBRARY.strategy;

import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.Customer;

public class BookStatusValidate implements ICheckValidationStrategy {

	// kiem tra xem sach con hay het
	@Override
	public boolean validate(Book book, Customer customer) {
		if (book == null || !book.isStatus()) {
			return false;
		}
		return true; // tra ve true neu con sach, false neu het sach
	}
}
