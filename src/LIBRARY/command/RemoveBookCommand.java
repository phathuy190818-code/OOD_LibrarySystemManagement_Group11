package LIBRARY.command;

import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.BookService;

// Lenh xoa sach khoi he thong.
public class RemoveBookCommand implements Command {

	// Doi tuong xu ly nghiep vu sach.
	private BookService bookService;

	// Ma sach can xoa.
	private String id;
	private Book removed;

	public RemoveBookCommand(BookService bookService, String id) {
		this.bookService = bookService;
		this.id = id;
	}

//Ham thuc thi
	public boolean execute() {
		removed = bookService.findBookById(id);
		// Goi BookService de thuc hien chuc nang xoa sach.
		return bookService.removeBook(id);
	}

	@Override
	public boolean undo() {
		// TODO Auto-generated method stub
		return bookService.addBook(removed);
	}

}