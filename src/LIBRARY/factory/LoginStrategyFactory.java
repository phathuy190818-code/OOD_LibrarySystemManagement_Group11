package LIBRARY.factory;

import LIBRARY.strategy.*;

/**
 * Class LoginStrategyFactory: Thanh phan Factory/Enum: chon doi tuong hoac kieu xu ly phu hop.
 */
public class LoginStrategyFactory {
	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	public LoginStrategy createStrategy(LoginType type) {
		// Factory giup chon Strategy ma khong can if/else trong man hinh dang nhap.
		// Neu chon PHONE thi tao PhoneLoginStrategy.
		if (type == LoginType.PHONE) {
			/**
			 * Khai bao hop dong/phuong thuc PhoneLoginStrategy ma class trien khai phai dinh nghia.
			 */
			return new PhoneLoginStrategy();
		}
		// Mac dinh la dang nhap bang EMAIL.
		return new EmailLoginStrategy();
	}
}
