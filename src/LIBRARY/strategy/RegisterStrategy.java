package LIBRARY.strategy;

import LIBRARY.factory.*;
import LIBRARY.mvc.model.*;

/**
 * Interface RegisterStrategy: Thanh phan Strategy: tach thuat toan de co the thay doi hanh vi linh hoat.
 */
public interface RegisterStrategy {
	// Moi cach dang ki se tu cai dat logic rieng cua minh.
	// Interface nay giup RegisterSystem lam viec voi nhieu cach dang ki khac nhau.
	boolean register(User user, AuthService authService);
}
