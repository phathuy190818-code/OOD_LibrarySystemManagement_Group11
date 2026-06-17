package LIBRARY.mvc.controller;

import LIBRARY.factory.*;
import LIBRARY.mvc.model.*;
import LIBRARY.mvc.view.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Class RegisterController: Controller trong mo hinh MVC: nhan su kien tu View va goi Model/Service xu ly.
 */
public class RegisterController {
	// View la man hinh dang ki, dung de lay thong tin nguoi dung nhap.
	private RegisterView view;
	// RegisterSystem xu ly nghiep vu dang ki tai khoan.
	private RegisterSystem registerSystem;
	// AppController dung de chuyen qua lai giua cac man hinh.
	private AppController appController;

	/**
	 * Constructor khoi tao doi tuong RegisterController va gan cac phu thuoc/du lieu ban dau.
	 */
	public RegisterController(RegisterView view, RegisterSystem registerSystem, AppController appController) {
		this.view = view;
		this.registerSystem = registerSystem;
		this.appController = appController;
		bindEvents();
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	private void bindEvents() {
		// Khi bam nut "Dang ki", Controller se lay du lieu va goi register().
		view.addRegisterListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				register();
			}
		});

		// Khi bam "Quay lai dang nhap", ung dung hien lai man hinh dang nhap.
		view.addBackToLoginListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				appController.showLoginView();
			}
		});
	}

	/**
	 * Xu ly dang ki tai khoan va kiem tra dieu kien hop le.
	 */
	private void register() {
		// Xac dinh nguoi dung dang ki bang Email hay So dien thoai.
		RegisterType type = view.getRegisterType();
		String account = view.getAccount();
		// Neu dang ki bang Email thi gan account vao email, phone de trong.
		String email = type == RegisterType.EMAIL ? account : "";
		// Neu dang ki bang Phone thi gan account vao phoneNumber, email de trong.
		String phoneNumber = type == RegisterType.PHONE ? account : "";

		User user;
		// Dua vao vai tro tren giao dien de tao dung doi tuong Librarian hoac Customer.
		if (view.getUserRole() == UserRole.LIBRARIAN) {
			user = new Librarian(view.getCustomerId(), view.getCustomerName(), email, phoneNumber, view.getPassword());
		} else {
			user = new Customer(view.getCustomerId(), view.getCustomerName(), email, phoneNumber, view.getPassword(),
					false);
		}

		// Controller khong tu them Customer vao database, ma uy quyen cho RegisterSystem.
		boolean result = registerSystem.register(user, view.isAgreedTerms(), type);
		if (!result) {
			// Dang ki that bai khi thieu thong tin, chua dong y dieu khoan, hoac bi trung tai khoan.
			view.showMessage("Dang ki that bai! Kiem tra thong tin, dieu khoan hoac tai khoan da ton tai.");
			return;
		}
		// Rieng dang ki bang so dien thoai, kiem tra lai xem tai khoan vua tao co dang nhap bang phone duoc khong.
		if (type == RegisterType.PHONE
				&& registerSystem.getAuthService().loginByPhone(phoneNumber, view.getPassword()) == null) {
			view.showMessage("Dang ki thanh cong nhung chua kiem tra duoc dang nhap bang so dien thoai.");
			return;
		}
		// Dang ki thanh cong thi quay lai man hinh dang nhap va dien san tai khoan vua dang ki.
		view.showMessage("Dang ki thanh cong! Ban co the dang nhap.");
		appController.showLoginView(type == RegisterType.PHONE ? LoginType.PHONE : LoginType.EMAIL, account);
	}
}
