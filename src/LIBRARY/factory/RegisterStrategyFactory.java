package LIBRARY.factory;

import LIBRARY.strategy.*;

/**
 * Class RegisterStrategyFactory: Thanh phan Factory/Enum: chon doi tuong hoac kieu xu ly phu hop.
 */
public class RegisterStrategyFactory {
	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	public RegisterStrategy createStrategy(RegisterType type) {
		// Factory chiu trach nhiem chon dung Strategy theo kieu dang ki.
		// Neu chon PHONE thi tao PhoneRegisterStrategy.
		if (type == RegisterType.PHONE) {
			/**
			 * Khai bao hop dong/phuong thuc PhoneRegisterStrategy ma class trien khai phai dinh nghia.
			 */
			return new PhoneRegisterStrategy();
		}
		// Mac dinh la dang ki bang EMAIL.
		return new EmailRegisterStrategy();
	}
}
