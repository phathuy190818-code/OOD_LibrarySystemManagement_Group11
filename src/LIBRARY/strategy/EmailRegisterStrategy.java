package LIBRARY.strategy;

import LIBRARY.factory.*;
import LIBRARY.mvc.model.*;

/**
 * Class EmailRegisterStrategy: Thanh phan Strategy: tach thuat toan de co the thay doi hanh vi linh hoat.
 */
public class EmailRegisterStrategy implements RegisterStrategy {
	/**
	 * Xu ly dang ki tai khoan va kiem tra dieu kien hop le.
	 */
	@Override
	public boolean register(User user, AuthService authService) {
		// Dang ki mac dinh cua he thong: dung email va mat khau.
		// Viec kiem tra email trung hay rong duoc giao cho AuthService.
		return authService.registerByEmail(user);
	}
}
