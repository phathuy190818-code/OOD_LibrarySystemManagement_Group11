package LIBRARY.mvc.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

import LIBRARY.command.AddBookCommand;
import LIBRARY.command.Command;
import LIBRARY.command.CommandInvoker;
import LIBRARY.command.RemoveBookCommand;
import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.BookDetail;
import LIBRARY.mvc.model.Customer;
import LIBRARY.mvc.model.LibrarySystem;
import LIBRARY.mvc.model.ReturnBookResult;
import LIBRARY.mvc.view.LibrarianView;
import LIBRARY.strategy.BookReport;
import LIBRARY.strategy.CustomerReport;
import LIBRARY.util.DateUtil;

/**
 * Class LibrarianController: Controller trong mo hinh MVC: nhan su kien tu View
 * va goi Model/Service xu ly.
 */
public class LibrarianController {
	private LibrarianView view;
	private LibrarySystem system;
	private AppController appController;
	private CommandInvoker invoker;

	/**
	 * Constructor khoi tao doi tuong LibrarianController va gan cac phu thuoc/du
	 * lieu ban dau.
	 */
	public LibrarianController(LibrarianView view, LibrarySystem system, AppController appController) {
		this.view = view;
		this.system = system;
		this.appController = appController;
		this.invoker = new CommandInvoker();
		bindEvents();
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	private void bindEvents() {
		view.addAddBookListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				addBook();
			}
		});

		view.addRemoveBookListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				removeBook();
			}
		});

		view.addBorrowBookListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				borrowBook();
			}
		});

		view.addReturnBookListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				returnBook();
			}
		});

		view.addCustomerReportListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				system.getReportService().setStrategy(new CustomerReport(system.getDatabases()));
				view.showReport(system.getReportService().generateReport());
			}
		});

		view.addBookReportListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				system.getReportService().setStrategy(new BookReport(system.getDatabases()));
				view.showReport(system.getReportService().generateReport());
			}
		});

		view.addRefreshListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				refreshAll();
			}
		});

		view.addLogoutListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				appController.showLoginView();
			}
		});
	}

	/**
	 * Them du lieu hoac doi tuong moi vao danh sach/bo quan ly.
	 */
	private void addBook() {
		if (isBlank(view.getBookId()) || isBlank(view.getTitleText())) {
			view.showMessage("Ma sach va ten sach khong duoc de trong!");
			return;
		}

		Book book = new Book(view.getBookId(), view.getTitleText(), view.getAuthor(), view.getCategory(), true,
				view.getPrice(), 0);
		Command command = new AddBookCommand(system.getBookService(), book);
		boolean result = invoker.run(command);

		if (result) {
			// Luu them BookDetail de man hinh nguoi dung co the xem chi tiet sach vua them.
			system.getDatabases().addBookDetail(new BookDetail(view.getBookId(), view.getTitleText(),
					view.getQuantity(), view.getAuthor(), view.getCategory(), view.getPrice()));
			view.clearBookForm();
			view.showMessage("Them thanh cong!");
		} else {
			view.showMessage("Them sach khong thanh cong!");
		}
		refreshAll();
	}

	/**
	 * Xoa du lieu khoi danh sach neu thoa dieu kien nghiep vu.
	 */
	private void removeBook() {
		String id = view.askRemoveBookId();
		if (isBlank(id)) {
			return;
		}

		Command command = new RemoveBookCommand(system.getBookService(), id);
		boolean result = invoker.run(command);
		view.showMessage(result ? "Xoa thanh cong!" : "Xoa sach khong thanh cong!");
		refreshAll();
	}

	// xu li chuc nang muon sach (thu thu se thuc hien)
	private void borrowBook() {
		// lay quyen sach,khach hàng co id trung voi id duoc lay tu view
		Book book = system.getDatabases().findBookById(view.getBorrowBookId());
		Customer customer = system.getDatabases().findCustomerById(view.getCustomerId());
		Date borrowDate = DateUtil.today(); // ngay muon la ngay hien tai
		// han tra = ngay hien tai + so ngay muon muon duoc nhap tu view
		Date dueDate = DateUtil.addDays(borrowDate, view.getBorrowDays());

		// tien hanh muon sach
		boolean result = system.getBorrowService().borrowBook(book, customer, borrowDate, dueDate);
		view.showMessage(result ? "Muon sach thanh cong!" : "Muon sach khong thanh cong!");
		// neu muon sach thanh cong (result = true) se hien thi thong bao "muon thanh
		// cong" va nguoc lai
		refreshAll();
	}

	/**
	 * Xu ly nghiep vu tra sach, tinh tre han/phat neu co.
	 */
	private void returnBook() {
		Book book = system.getDatabases().findBookById(view.getReturnBookId());
		ReturnBookResult result = system.getReturnBookService().returnBookWithResult(book, DateUtil.today());
		String message = result.getMessage();
		if (result.getOverdueDays() > 0) {
			message += "\nSo ngay tre: " + result.getOverdueDays() + "\nTien phat: " + result.getFine();
		}
		view.showMessage(message);
		refreshAll();
	}

	// Tai lai du lieu moi nhat tu Model len View.
	public void refreshAll() {
		view.refreshBooks(system.getDatabases().getBooks());
		view.refreshCustomers(system.getDatabases().getCustomers());
		view.refreshHistories(system.getDatabases().getHistories());
	}

	/**
	 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
	 */
	private boolean isBlank(String value) {
		return value == null || value.trim().equals("");
	}
}
