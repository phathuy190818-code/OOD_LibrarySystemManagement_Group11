package LIBRARY.mvc.model;

import LIBRARY.strategy.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BorrowService {
	private LibraryDatabase database;
	private List<ICheckValidationStrategy> validators = new ArrayList<ICheckValidationStrategy>();

	
	
	public BorrowService(LibraryDatabase database) {
		super();
		this.database = database;
		// Them cac chien luoc kiem tra hien tai.
		validators.add(new BookStatusValidate());
		validators.add(new CustomerViolationValidation());
		validators.add(new NumberOfBookBorrowed(database));
	}

	public BorrowService(LibraryDatabase database, FineStrategy fineStrategy) {
		this(database);
	}

	// them cac chien luoc kiem tra sau nay
	public void addValidator(ICheckValidationStrategy validator) {
		this.validators.add(validator);
	}

	// thuc hien muon sach
	public boolean borrowBook(Book book, Customer customer, Date borrowDate, Date dueDate) {
		// lay tat ca cac chien luoc de kiem tra
		for (int i = 0; i < validators.size(); i++) {
			if (!validators.get(i).validate(book, customer)) {
				return false; // 1 chien luoc false -> kh cho muon sach
			}
		}
		book.setStatus(false);

		BorrowHistory history = new BorrowHistory(book, customer, borrowDate, null, dueDate);
		database.addHistory(history);
		customer.addBorrowedBook(book);
		return true;
	}
}
