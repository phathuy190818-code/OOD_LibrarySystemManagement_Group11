package LIBRARY.mvc.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.swing.Timer;

import LIBRARY.observer.NotificationObserver;
import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.BookDetail;
import LIBRARY.mvc.model.Customer;
import LIBRARY.mvc.model.LibrarySystem;
import LIBRARY.mvc.model.ReturnBookResult;
import LIBRARY.mvc.model.User;
import LIBRARY.mvc.view.MainView;
import LIBRARY.strategy.AuthorStrategy;
import LIBRARY.strategy.CategoryStrategy;
import LIBRARY.strategy.KeywordStrategy;
import LIBRARY.util.DateUtil;

/**
 * Class MainController: Controller trong mo hinh MVC: nhan su kien tu View va goi Model/Service xu ly.
 */
public class MainController implements NotificationObserver {
	private MainView view;
	private LibrarySystem system;
	private AppController appController;
	private Set<String> displayedNotificationKeys = new HashSet<String>();
	private Timer dueBookTimer;

	/**
	 * Constructor khoi tao doi tuong MainController va gan cac phu thuoc/du lieu ban dau.
	 */
	public MainController(MainView view, LibrarySystem system, AppController appController) {
		this.view = view;
		this.system = system;
		this.appController = appController;
		this.system.getNotificationService().addObserver(this);
		bindEvents();
		view.showBooks(system.getDatabases().getBooks());
		startDueBookNotificationTimer();
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	private void bindEvents() {
		view.addSearchListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				searchBooks();
			}
		});

		view.addBorrowListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				view.showSelectedBookInBorrowPanel();
			}
		});

		view.addConfirmBorrowListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				borrowSelectedBook();
			}
		});

		view.addReserveListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				reserveSelectedBook();
			}
		});

		view.addDetailListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				showSelectedBookDetail();
			}
		});

		view.addConfirmReturnListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				returnSelectedBook();
			}
		});
		view.addPayFineListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				payFine();
			}
		});
		view.addReturnRefreshListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				refreshReturnFineData();
			}
		});

		view.addNotificationRefreshListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				refreshDueBookNotifications();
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
	 * Tim sach theo Strategy hien tai nhu tu khoa, tac gia hoac the loai.
	 */
	private void searchBooks() {
		String type = view.getSearchType();
		if ("Tac gia".equals(type)) {
			system.getBookService().setSearchStrategy(new AuthorStrategy());
		} else if ("The loai".equals(type)) {
			system.getBookService().setSearchStrategy(new CategoryStrategy());
		} else {
			system.getBookService().setSearchStrategy(new KeywordStrategy());
		}
		List<Book> result = system.searchBook(view.getSearchKeyword());
		view.showBooks(result);
		if (result.size() == 0) {
			view.showMessage("Khong tim thay sach!");
		}
	}

	
	private void borrowSelectedBook() {
		Customer customer = getCurrentCustomer();
		if (customer == null) {
			view.showMessage("Chuc nang muon sach chi danh cho nguoi dung.");
			return;
		}

		Book book = system.getDatabases().findBookById(view.getSelectedBookId());
		Date borrowDate;
		Date dueDate;
		// dung try catch co the phat sinh ngoai le neu nguoi dung nhap khong dung dinh dang
		try {
			//DateUtil.parse() chuyen du lieu nhap tu String sang Date
			borrowDate = DateUtil.parse(view.getBorrowDate());
			dueDate = DateUtil.parse(view.getDueDate());
		} catch (Exception e) {
			view.showMessage("Ngay khong hop le! Vi du dung: 2026-06-15");
			return;
		}

		boolean success = system.getBorrowService().borrowBook(book, customer, borrowDate, dueDate);
		if (success) {
			view.showMessage("Muon sach thanh cong!");
			refreshUserData();
			view.showHomeCard();
		} else {
			view.showMessage("Muon sach that bai!");
		}
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	private void showSelectedBookDetail() {
		String bookId = view.getSelectedBookId();
		if (bookId.equals("")) {
			view.showMessage("Vui long chon sach!");
			return;
		}
		Book book = system.getDatabases().findBookById(bookId);
		BookDetail detail = system.viewBookDetail(bookId);
		view.showBookDetail(detail, book);
	}

	
	private void reserveSelectedBook() {
		Customer customer = getCurrentCustomer();
		if (customer == null) {
			view.showMessage("Chuc nang dat giu cho chi danh cho nguoi dung.");
			return;
		}

		//lay quyen sach co id trung voi id duoc lay tu view
		Book book = system.getDatabases().findBookById(view.getSelectedBookId());
		if (book == null) {
			view.showMessage("Vui long chon sach!");
			return;
		}

		//tien hanh dat giu cho
		boolean success = system.getReservationService().reserveAvailableBook(book, customer);
		if (success) {
			view.showMessage("Dat giu cho thanh cong!");
			refreshUserData();
		} else {
			view.showMessage("Dat giu cho that bai! Chi dat duoc sach dang muon va khach hang khong vi pham.");
		}
	}

	/**
	 * Xu ly nghiep vu tra sach, tinh tre han/phat neu co.
	 */
	private void returnSelectedBook() {
		String bookId = view.getSelectedReturnBookId();
		if (bookId.equals("")) {
			view.showMessage("Vui long chon sach can tra!");
			return;
		}

		Date actualReturnDate;
		try {
			actualReturnDate = DateUtil.parse(view.getActualReturnDate());
		} catch (Exception e) {
			view.showMessage("Ngay tra khong hop le! Vi du dung: 2026-06-15");
			return;
		}

		Book book = system.getDatabases().findBookById(bookId);
		ReturnBookResult result = system.getReturnBookService().returnBookWithResult(book, actualReturnDate);
		String message = result.getMessage();
		if (result.getOverdueDays() > 0) {
			message += "\nSo ngay tre: " + result.getOverdueDays() + "\nTien phat: " + result.getFine();
		}
		view.showMessage(message);
		refreshUserData();
	}

	/**
	 * Tai lai du lieu moi nhat tu Model len View.
	 */
	public void refreshUserData() {
		view.showBooks(system.getDatabases().getBooks());
		Customer customer = getCurrentCustomer();
		if (customer != null) {
			system.getFineService().refreshFinePreview(customer, DateUtil.today());
			view.showBorrowedBooks(system.getDatabases().getHistories(), customer);
		}
		refreshDueBookNotifications();
	}
	// Fine preview flow:
		// Duoc goi khi nguoi dung bam nut "Lam moi" trong trang Tra sach.
		// Method nay khong tra sach va khong danh dau khach vi pham.
		// No chi yeu cau FineService tinh lai tien phat tam tinh den ngay hien tai,
		// sau do refresh bang de cot "Tien phat" cap nhat ma khong can bam Tra sach.
		private void refreshReturnFineData() {
			Customer customer = getCurrentCustomer();
			if (customer == null) {
				view.showMessage("Chuc nang lam moi tien phat chi danh cho nguoi dung.");
				return;
			}
			system.getFineService().refreshFinePreview(customer, DateUtil.today());
			refreshUserData();
			view.showMessage("Da lam moi tien phat den ngay " + DateUtil.format(DateUtil.today()));
		}

	/**
	 * Xu ly thong bao cho nguoi dung theo Observer pattern.
	 */
	@Override
	public void onNotification(Customer customer, String message) {
		Customer currentCustomer = getCurrentCustomer();
		if (customer == null || message == null || currentCustomer == null || customer != currentCustomer) {
			return;
		}
		String key = customer.getId() + "|" + message;
		if (!displayedNotificationKeys.add(key)) {
			return;
		}
		view.addNotification(message, DateUtil.format(DateUtil.today()));
	}

	/**
	 * Xu ly thong bao cho nguoi dung theo Observer pattern.
	 */
	private void startDueBookNotificationTimer() {
		dueBookTimer = new Timer(60000, new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				refreshDueBookNotifications();
			}
		});
		dueBookTimer.setInitialDelay(0);
		dueBookTimer.start();
	}
	private void payFine() {
		Customer customer = getCurrentCustomer();
		if (customer == null) {
			view.showMessage("Chuc nang thanh toan phat chi danh cho nguoi dung.");
			return;
		}

		double totalFine = system.getPayment().getTotalFine(customer);
		if (totalFine <= 0) {
			view.showMessage("Khach hang khong co tien phat can thanh toan.");
			return;
		}

		boolean success = system.getPayment().confirmPayment(customer);
		if (success) {
			view.showMessage("Thanh toan thanh cong! Tong tien phat: " + totalFine);
		} else {
			view.showMessage("Thanh toan that bai! Tong tien phat: " + totalFine);
		}
		refreshUserData();
	}

	/**
	 * Tai lai du lieu moi nhat tu Model len View.
	 */
	private void refreshDueBookNotifications() {
		system.getDueBookNotificationService().notifyDueBooks(DateUtil.today(), 3);
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	private Customer getCurrentCustomer() {
		User user = view.getCurrentUser();
		if (user instanceof Customer) {
			return (Customer) user;
		}
		return null;
	}
}
