package LIBRARY.command;

import LIBRARY.mvc.model.BookService;

// Lenh xoa sach khoi he thong.
public class RemoveBookCommand implements Command {

	// Doi tuong xu ly nghiep vu sach.
	private BookService bookService;

	// Ma sach can xoa.
	private String id;

	public RemoveBookCommand(BookService bookService, String id) {
		this.bookService = bookService;
		this.id = id;
	}

//Ham thuc thi
	public boolean execute() {

		// Goi BookService de thuc hien chuc nang xoa sach.
		return bookService.removeBook(id);
	}
}