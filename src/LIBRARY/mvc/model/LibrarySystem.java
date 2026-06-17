package LIBRARY.mvc.model;

import LIBRARY.adapter.BankPaymentGateway;
import LIBRARY.decorator.OutOfStockDecorator;
import LIBRARY.observer.CustomerNotificationObserver;
import LIBRARY.observer.DueBookNotificationService;
import LIBRARY.observer.NotificationService;
import LIBRARY.strategy.*;

import java.util.List;

/**
 * Class LibrarySystem: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class LibrarySystem {
	private LibraryDatabase databases;
	private BookService bookService;
	private BookDetailService detailService;
	private BorrowService borrowService;
	private ReturnBookService returnBookService;
	private ReportService reportService;
	private AuthService authService;
	private FineStrategy fineStrategy;
	private RegisterSystem registerSystem;
	private LoginSystem loginSystem;
	private NotificationService notificationService;
	private ReservationService reservationService;
	private ReservationPickUpService reservationPickUpService;
	private FineService fineService;
	private Payment payment;
	private DueBookNotificationService dueBookNotificationService;

	/**
	 * Constructor khoi tao doi tuong LibrarySystem va gan cac phu thuoc/du lieu ban dau.
	 */
	public LibrarySystem() {
		super();
		this.databases = new LibraryDatabase();
		this.bookService = new BookService(databases);
		this.detailService = new OutOfStockDecorator(new BasicBookDetailService(databases));
		this.fineStrategy = new FineStrategy(5000);
		this.borrowService = new BorrowService(databases, fineStrategy);
		this.returnBookService = new ReturnBookService(databases, fineStrategy);
		this.reportService = new ReportService();
		this.authService = new AuthService(databases);
		this.registerSystem = new RegisterSystem(authService);
		this.loginSystem = new LoginSystem(authService);
		this.notificationService = new NotificationService();
		this.notificationService.addObserver(new CustomerNotificationObserver());
		this.reservationService = new ReservationService(databases, notificationService);
		this.returnBookService.setReservationService(reservationService);
		this.reservationPickUpService = new ReservationPickUpService(databases, borrowService, notificationService);
		this.fineService = new FineService(databases, fineStrategy);
		this.payment = new Payment(fineService, new BankPaymentGateway());
		this.dueBookNotificationService = new DueBookNotificationService(databases, notificationService);
		this.bookService.setReservationService(reservationService);

	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public LibraryDatabase getDatabases() {
		return databases;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public BookService getBookService() {
		return bookService;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public BookDetailService getDetailService() {
		return detailService;
	}

	/**
	 * Tim sach theo Strategy hien tai nhu tu khoa, tac gia hoac the loai.
	 */
	public List<Book> searchBook(String keyword) {
		return bookService.findBook(keyword);
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	public BookDetail viewBookDetail(String bookId) {
		return detailService.getBookDetail(bookId);
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public BorrowService getBorrowService() {
		return borrowService;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public ReturnBookService getReturnBookService() {
		return returnBookService;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public ReportService getReportService() {
		return reportService;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public AuthService getAuthService() {
		return authService;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public FineStrategy getFineStrategy() {
		return fineStrategy;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public RegisterSystem getRegisterSystem() {
		return registerSystem;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public LoginSystem getLoginSystem() {
		return loginSystem;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public NotificationService getNotificationService() {
		return notificationService;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public ReservationService getReservationService() {
		return reservationService;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public ReservationPickUpService getReservationPickUpService() {
		return reservationPickUpService;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public FineService getFineService() {
		return fineService;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public Payment getPayment() {
		return payment;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public DueBookNotificationService getDueBookNotificationService() {
		return dueBookNotificationService;
	}

}
