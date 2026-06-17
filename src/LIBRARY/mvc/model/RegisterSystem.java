package LIBRARY.mvc.model;

import LIBRARY.factory.*;
import LIBRARY.strategy.*;

/**
 * Class RegisterSystem: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class RegisterSystem {
	// AuthService xu ly kiem tra tai khoan va them user vao database.
	private AuthService authService;
	// Factory tao Strategy dang ki theo Email hoac Phone.
	private RegisterStrategyFactory strategyFactory;

	/**
	 * Constructor khoi tao doi tuong RegisterSystem va gan cac phu thuoc/du lieu ban dau.
	 */
	public RegisterSystem(AuthService authService) {
		super();
		this.authService = authService;
		this.strategyFactory = new RegisterStrategyFactory();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public AuthService getAuthService() {
		// Cho Controller kiem tra lai mot so truong hop dac biet sau khi dang ki.
		return authService;
	}

	/**
	 * Xu ly dang ki tai khoan va kiem tra dieu kien hop le.
	 */
	public boolean register(User user, boolean agreedTerms) {
		// Neu khong truyen kieu dang ki thi mac dinh dang ki bang Email.
		return register(user, agreedTerms, RegisterType.EMAIL);
	}

	

	/**
	 * Xu ly dang ki tai khoan va kiem tra dieu kien hop le.
	 */
	public boolean register(User user, boolean agreedTerms, RegisterType type) {
		if (!agreedTerms) {
			// Bat buoc phai dong y dieu khoan moi duoc dang ki.
			return false;
		}
		// RegisterSystem khong can biet chi tiet dang ki bang email hay so dien thoai.
		RegisterStrategy strategy = strategyFactory.createStrategy(type);
		return strategy.register(user, authService);
	}
}
