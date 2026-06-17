package LIBRARY.mvc.controller;

import LIBRARY.factory.*;
import LIBRARY.mvc.model.*;
import LIBRARY.mvc.view.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Class LoginController: Controller trong mo hinh MVC: nhan su kien tu View va goi Model/Service xu ly.
 */
public class LoginController {
	// View la man hinh dang nhap, dung de lay du lieu nguoi dung nhap vao.
	private LoginView view;
	// LoginSystem la lop xu ly luong dang nhap o tang Model/Service.
	private LoginSystem loginSystem;
	// AppController dung de chuyen man hinh sau khi dang nhap thanh cong.
	private AppController appController;

	/**
	 * Constructor khoi tao doi tuong LoginController va gan cac phu thuoc/du lieu ban dau.
	 */
	public LoginController(LoginView view, LoginSystem loginSystem, AppController appController) {
		this.view = view;
		this.loginSystem = loginSystem;
		this.appController = appController;
		bindEvents();
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	private void bindEvents() {
		// Khi nguoi dung bam nut "Dang nhap" tren giao dien thi goi ham login().
		view.addLoginListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				login();
			}
		});

		// Khi nguoi dung bam "Dang ki tai khoan" thi chuyen sang man hinh dang ki.
		view.addOpenRegisterListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				appController.showRegisterView();
			}
		});
	}

	/**
	 * Xu ly dang nhap, chon dung cach dang nhap va kiem tra mat khau.
	 */
	private void login() {
		// Lay tai khoan, mat khau va kieu dang nhap tu giao dien.
		String account = view.getAccount();
		String password = view.getPassword();
		LoginType type = view.getLoginType();

		// Controller lay input tu View va goi Model/Service de xu ly nghiep vu.
		User user = loginSystem.login(account, password, type);
		if (user == null) {
			// Neu LoginSystem tra ve null nghia la khong tim thay user hop le.
			view.showMessage("Dang nhap that bai! Tai khoan khong ton tai hoac sai mat khau.");
			return;
		}
		// Neu co User tra ve thi dang nhap thanh cong va chuyen vao man hinh chinh.
		view.showMessage("Dang nhap thanh cong!");
		appController.showMainView(user);
	}
}
