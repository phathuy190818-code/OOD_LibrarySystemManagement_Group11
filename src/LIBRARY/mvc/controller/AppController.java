package LIBRARY.mvc.controller;

import LIBRARY.factory.LoginType;
import LIBRARY.mvc.model.Librarian;
import LIBRARY.mvc.model.User;
import LIBRARY.mvc.view.LibrarianView;
import LIBRARY.mvc.view.LoginView;
import LIBRARY.mvc.view.MainView;
import LIBRARY.mvc.view.RegisterView;
import LIBRARY.mvc.view.ReturnBookView;

/**
 * Class AppController: Controller trong mo hinh MVC: nhan su kien tu View va goi Model/Service xu ly.
 */
public class AppController {
	private LoginView loginView;
	private RegisterView registerView;
	private MainView mainView;
	private LibrarianView librarianView;
	private ReturnBookView returnBookView;
	private User currentUser;

	/**
	 * Constructor khoi tao doi tuong AppController va gan cac phu thuoc/du lieu ban dau.
	 */
	public AppController(LoginView loginView, RegisterView registerView, MainView mainView, LibrarianView librarianView,
			ReturnBookView returnBookView) {
		this.loginView = loginView;
		this.registerView = registerView;
		this.mainView = mainView;
		this.librarianView = librarianView;
		this.returnBookView = returnBookView;
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showLoginView() {
		showLoginView(null, "");
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showLoginView(LoginType selectedLoginType) {
		showLoginView(selectedLoginType, "");
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showLoginView(LoginType selectedLoginType, String account) {
		registerView.setVisible(false);
		mainView.setVisible(false);
		librarianView.setVisible(false);
		returnBookView.setVisible(false);
		currentUser = null;
		mainView.showUser(null);
		loginView.clearForm();
		if (selectedLoginType != null) {
			loginView.setLoginType(selectedLoginType);
		}
		loginView.setAccount(account);
		loginView.setVisible(true);
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showRegisterView() {
		loginView.setVisible(false);
		mainView.setVisible(false);
		librarianView.setVisible(false);
		returnBookView.setVisible(false);
		registerView.clearForm();
		registerView.setVisible(true);
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showMainView(User user) {
		currentUser = user;
		showMainView();
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showMainView() {
		loginView.setVisible(false);
		registerView.setVisible(false);
		returnBookView.setVisible(false);
		if (currentUser instanceof Librarian) {
			mainView.setVisible(false);
			librarianView.showUser(currentUser);
			librarianView.setVisible(true);
		} else {
			librarianView.setVisible(false);
			mainView.showUser(currentUser);
			mainView.setVisible(true);
		}
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showReturnBookView() {
		loginView.setVisible(false);
		registerView.setVisible(false);
		mainView.setVisible(false);
		librarianView.setVisible(false);
		returnBookView.clearForm();
		returnBookView.setVisible(true);
	}
}
