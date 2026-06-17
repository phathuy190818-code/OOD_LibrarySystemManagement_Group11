package LIBRARY.decorator;

import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.Customer;
import LIBRARY.strategy.ICheckValidationStrategy;


public class InvertValidationDecorator implements ICheckValidationStrategy {
	private ICheckValidationStrategy originalStrategy;
	
	//lay chien luoc can dao nguoc ket qua
	public InvertValidationDecorator(ICheckValidationStrategy originalStrategy) {
		this.originalStrategy = originalStrategy;
	}

	@Override
	public boolean validate(Book book, Customer customer) {
		// Dao nguoc ket qua cua mot chien luoc validation co san.
		return !originalStrategy.validate(book, customer);
	}
}
