package LIBRARY.strategy;

import LIBRARY.factory.*;
import LIBRARY.mvc.model.*;

/**
 * Interface LoginStrategy: Thanh phan Strategy: tach thuat toan de co the thay doi hanh vi linh hoat.
 */
public interface LoginStrategy {
	// Moi cach dang nhap se co cach tim tai khoan rieng.
	// Vi du: EmailLoginStrategy tim bang email, PhoneLoginStrategy tim bang so dien thoai.
	User login(String account, String password, AuthService authService);
}
