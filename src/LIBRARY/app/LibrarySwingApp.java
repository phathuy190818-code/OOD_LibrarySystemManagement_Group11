package LIBRARY.app;

import LIBRARY.mvc.controller.AppController;
import LIBRARY.mvc.controller.LibrarianController;
import LIBRARY.mvc.controller.LoginController;
import LIBRARY.mvc.controller.MainController;
import LIBRARY.mvc.controller.RegisterController;
import LIBRARY.mvc.controller.ReturnBookController;
import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.BookDetail;
import LIBRARY.mvc.model.Customer;
import LIBRARY.mvc.model.Librarian;
import LIBRARY.mvc.model.LibrarySystem;
import LIBRARY.mvc.view.LibrarianView;
import LIBRARY.mvc.view.LoginView;
import LIBRARY.mvc.view.MainView;
import LIBRARY.mvc.view.RegisterView;
import LIBRARY.mvc.view.ReturnBookView;

import javax.swing.SwingUtilities;


 //Class LibrarySwingApp: Diem khoi dong ung dung: lap rap Model, View va Controller.

public class LibrarySwingApp {

	 // Ham main khoi dong ung dung Swing va tao cac thanh phan MVC.
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			
			 //Ham callback duoc Swing goi khi su kien xay ra.
			
			@Override
			public void run() {
				// Model/Service dung lai toan bo logic co san cua chuong trinh.
				LibrarySystem system = new LibrarySystem();
				addSampleBooks(system);

				// View chi phu trach giao dien, khong xu ly database.
				LoginView loginView = new LoginView();
				RegisterView registerView = new RegisterView();
				MainView mainView = new MainView();
				LibrarianView librarianView = new LibrarianView();
				ReturnBookView returnBookView = new ReturnBookView();

				// Controller dung giua View va Model.
				AppController appController = new AppController(loginView, registerView, mainView, librarianView,
						returnBookView);
				
				 // Khai bao hop dong/phuong thuc LoginController ma class trien khai phai dinh nghia.
				
				new LoginController(loginView, system.getLoginSystem(), appController);
				
				 // Khai bao hop dong/phuong thuc RegisterController ma class trien khai phai dinh nghia.
				
				new RegisterController(registerView, system.getRegisterSystem(), appController);
				
				 // Khai bao hop dong/phuong thuc MainController ma class trien khai phai dinh nghia.
				
				new MainController(mainView, system, appController);
				
				 // Khai bao hop dong/phuong thuc LibrarianController ma class trien khai phai dinh nghia.
				 
				new LibrarianController(librarianView, system, appController);
				new ReturnBookController(returnBookView, system.getDatabases(), system.getReturnBookService(),
						appController);

				appController.showLoginView();
			}
		});
	}

	
	 // Them du lieu hoac doi tuong moi vao danh sach/bo quan ly.
	 
	private static void addSampleBooks(LibrarySystem system) {
		system.getDatabases().addLibrarian(new Librarian("L01", "Thu Thu", "lib@library.com", "0900000001", "123456"));
		system.getDatabases()
				.addCustomer(new Customer("C01", "Nguoi Dung", "user@library.com", "0900000002", "123456", false));

		system.getBookService().addBook(new Book("B01", "Lap trinh Java", "Nguyen Van A", "Cong nghe", true, 150000, 2020));
		system.getBookService().addBook(new Book("B02", "Co so du lieu", "Tran Van B", "Cong nghe", true, 120000, 2021));
		system.getBookService()
				.addBook(new Book("B03", "Phan tich thiet ke he thong", "Le Thi C", "Cong nghe", true, 180000, 2022));
		system.getBookService().addBook(new Book("B04", "Toan roi rac", "Pham Van D", "Toan hoc", true, 90000, 2019));
		system.getBookService().addBook(new Book("B05", "Ky nang giao tiep", "Hoang Thi E", "Ky nang", true, 80000, 2023));

		system.getDatabases().addBookDetail(new BookDetail("B01", "Lap trinh Java", 3, "Nguyen Van A", "Cong nghe", 150000));
		system.getDatabases().addBookDetail(new BookDetail("B02", "Co so du lieu", 2, "Tran Van B", "Cong nghe", 120000));
		system.getDatabases()
				.addBookDetail(new BookDetail("B03", "Phan tich thiet ke he thong", 1, "Le Thi C", "Cong nghe", 180000));
		system.getDatabases().addBookDetail(new BookDetail("B04", "Toan roi rac", 5, "Pham Van D", "Toan hoc", 90000));
		system.getDatabases().addBookDetail(new BookDetail("B05", "Ky nang giao tiep", 4, "Hoang Thi E", "Ky nang", 80000));
	}
}
