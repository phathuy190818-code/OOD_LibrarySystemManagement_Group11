package LIBRARY.strategy;

import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.Customer;

public interface ICheckValidationStrategy {
	boolean validate(Book book, Customer customer);
}
