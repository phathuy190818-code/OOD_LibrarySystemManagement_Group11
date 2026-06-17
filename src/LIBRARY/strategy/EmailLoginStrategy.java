package LIBRARY.strategy;

import LIBRARY.factory.*;
import LIBRARY.mvc.model.*;

/**
 * Class EmailLoginStrategy: Thanh phan Strategy: tach thuat toan de co the thay doi hanh vi linh hoat.
 */
public class EmailLoginStrategy implements LoginStrategy {
	/**
	 * Xu ly dang nhap, chon dung cach dang nhap va kiem tra mat khau.
	 */
	@Override
	public User login(String account, String password, AuthService authService) {
		// account o day duoc hieu la email.
		// Strategy nay khong tu tim database ma goi AuthService de xu ly.
		return authService.loginByEmail(account, password);
	}
}
