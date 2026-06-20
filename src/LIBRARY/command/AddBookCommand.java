package LIBRARY.command;

import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.BookService;

// Lenh them sach vao he thong.
public class AddBookCommand implements Command {

	// Doi tuong xu ly nghiep vu sach.
	private BookService bookService;
	private Book book;

	public AddBookCommand(BookService bookService, Book book) {
		this.bookService = bookService;
		this.book = book;
	}

//Ham thuc thi
	public boolean execute() {

		// Goi BookService de thuc hien chuc nang them sach.
		return bookService.addBook(book);
	}

	@Override
	public boolean undo() {
		// TODO Auto-generated method stub
		return bookService.removeBook(book.getIdBook());
	}

}