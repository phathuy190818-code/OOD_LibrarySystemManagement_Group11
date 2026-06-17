package LIBRARY.mvc.model;

import LIBRARY.factory.*;
import LIBRARY.strategy.*;

/**
 * Class LoginSystem: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class LoginSystem {
	// AuthService chua logic tim tai khoan va kiem tra mat khau trong database.
	private AuthService authService;
	// Factory dung de tao dung Strategy theo kieu dang nhap.
	private LoginStrategyFactory strategyFactory;

	/**
	 * Constructor khoi tao doi tuong LoginSystem va gan cac phu thuoc/du lieu ban dau.
	 */
	public LoginSystem(AuthService authService) {
		super();
		this.authService = authService;
		this.strategyFactory = new LoginStrategyFactory();
	}

	/**
	 * Xu ly dang nhap, chon dung cach dang nhap va kiem tra mat khau.
	 */
	public User login(String email, String password) {
		// Ham mac dinh: neu khong truyen type thi he thong xem nhu dang nhap bang Email.
		return login(email, password, LoginType.EMAIL);
	}

	/**
	 * Xu ly dang nhap, chon dung cach dang nhap va kiem tra mat khau.
	 */
	public User login(String account, String password, LoginType type) {
		// LoginSystem chi dieu phoi, chon cach dang nhap cu the nam trong Strategy.
		LoginStrategy strategy = strategyFactory.createStrategy(type);
		User user = strategy.login(account, password, authService);
		if (user != null) {
			return user;
		}
		// Neu nguoi dung chon nham Email/Phone, he thong thu them kieu con lai.
		LoginType fallbackType = type == LoginType.PHONE ? LoginType.EMAIL : LoginType.PHONE;
		return strategyFactory.createStrategy(fallbackType).login(account, password, authService);
	}
}
