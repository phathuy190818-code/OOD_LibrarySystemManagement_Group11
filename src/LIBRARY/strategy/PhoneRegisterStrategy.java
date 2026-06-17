package LIBRARY.strategy;

import LIBRARY.factory.*;
import LIBRARY.mvc.model.*;

/**
 * Class PhoneRegisterStrategy: Thanh phan Strategy: tach thuat toan de co the thay doi hanh vi linh hoat.
 */
public class PhoneRegisterStrategy implements RegisterStrategy {
	/**
	 * Xu ly dang ki tai khoan va kiem tra dieu kien hop le.
	 */
	@Override
	public boolean register(User user, AuthService authService) {
		// Dang ki bang so dien thoai: dung so dien thoai va mat khau.
		// Viec kiem tra phone hop le duoc giao cho AuthService.
		return authService.registerByPhone(user);
	}
}
