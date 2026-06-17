package LIBRARY.strategy;

import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.Customer;


public class CustomerViolationValidation implements ICheckValidationStrategy {
	// kiem tra khach hang co vi pham hay khong
	@Override
	public boolean validate(Book book, Customer customer) {
		if (customer == null || customer.isViolation()) {
			return false;
		}
		return true; // tra ve true neu khach hang kh vi pham, false neu khach hang vi pham
	}
}
