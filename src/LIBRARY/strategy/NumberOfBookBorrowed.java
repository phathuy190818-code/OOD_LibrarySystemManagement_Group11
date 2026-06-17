package LIBRARY.strategy;

import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.Customer;
import LIBRARY.mvc.model.LibraryDatabase;

public class NumberOfBookBorrowed implements ICheckValidationStrategy {
	private LibraryDatabase database;

	public NumberOfBookBorrowed(LibraryDatabase database) {
		this.database = database;
	}

	// kiem tra xem so sach da muon co vuot qua 3 quyen chua
	@Override
	public boolean validate(Book book, Customer customer) {
		if (customer == null) {
			return false;
		}
		int borrowedCount = customer.getBorrowedBookCount();
		if (borrowedCount > 3) {
			return false;
		}
		return true; //tra ve true neu chua vuot qua so luong, fasle khi da vuot qua sl
	}
}
