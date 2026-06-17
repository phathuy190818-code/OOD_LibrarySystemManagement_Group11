package LIBRARY.strategy;

import LIBRARY.factory.*;
import LIBRARY.mvc.model.*;

/**
 * Class PhoneLoginStrategy: Thanh phan Strategy: tach thuat toan de co the thay doi hanh vi linh hoat.
 */
public class PhoneLoginStrategy implements LoginStrategy {
	/**
	 * Xu ly dang nhap, chon dung cach dang nhap va kiem tra mat khau.
	 */
	@Override
	public User login(String account, String password, AuthService authService) {
		// account o day duoc hieu la so dien thoai.
		// Strategy nay phu hop khi nguoi dung chon dang nhap bang phone.
		return authService.loginByPhone(account, password);
	}
}
