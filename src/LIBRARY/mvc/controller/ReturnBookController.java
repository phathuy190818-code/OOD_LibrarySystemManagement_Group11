package LIBRARY.mvc.controller;

import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.LibraryDatabase;
import LIBRARY.mvc.model.ReturnBookResult;
import LIBRARY.mvc.model.ReturnBookService;
import LIBRARY.mvc.view.ReturnBookView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

import LIBRARY.util.DateUtil;

/**
 * Class ReturnBookController: Controller trong mo hinh MVC: nhan su kien tu View va goi Model/Service xu ly.
 */
public class ReturnBookController {
	// View la man hinh tra sach, gom id sach, ngay tra va vung hien ket qua.
	private ReturnBookView view;
	// Database dung de tim sach theo id.
	private LibraryDatabase database;
	// ReturnBookService xu ly nghiep vu tra sach.
	private ReturnBookService returnBookService;
	// AppController dung de quay lai man hinh chinh.
	private AppController appController;

	/**
	 * Constructor khoi tao doi tuong ReturnBookController va gan cac phu thuoc/du lieu ban dau.
	 */
	public ReturnBookController(ReturnBookView view, LibraryDatabase database, ReturnBookService returnBookService,
			AppController appController) {
		this.view = view;
		this.database = database;
		this.returnBookService = returnBookService;
		this.appController = appController;
		bindEvents();
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	private void bindEvents() {
		// Khi bam nut "Tra sach", Controller goi ham returnBook().
		view.addReturnBookListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				returnBook();
			}
		});

		// Khi bam "Quay lai", tro ve man hinh chinh.
		view.addBackListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				appController.showMainView();
			}
		});
	}

	/**
	 * Xu ly nghiep vu tra sach, tinh tre han/phat neu co.
	 */
	private void returnBook() {
		Date actualReturnDate;
		try {
			// Chuyen chuoi ngay tra tren giao dien thanh Date, vi du: 2026-06-15.
			actualReturnDate = DateUtil.parse(view.getActualReturnDate());
		} catch (Exception e) {
			// Neu nguoi dung nhap sai dinh dang ngay thi dung luong xu ly va bao loi.
			view.showMessage("Ngay tra khong hop le! Vi du dung: 2026-06-15");
			return;
		}

		// Tim sach theo id nguoi dung nhap.
		Book book = database.findBookById(view.getBookId());
		// Goi Service tra sach, Service se cap nhat trang thai va tinh phat neu co.
		ReturnBookResult result = returnBookService.returnBookWithResult(book, actualReturnDate);
		// Hien thi ket qua len giao dien.
		view.showResult(buildResultMessage(result));
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private String buildResultMessage(ReturnBookResult result) {
		if (!result.isSuccess()) {
			// Neu tra sach that bai thi chi can hien thong bao loi.
			return result.getMessage();
		}

		// Neu thanh cong thi hien thong bao, kem so ngay tre va tien phat neu qua han.
		StringBuilder builder = new StringBuilder();
		builder.append(result.getMessage()).append("\n");
		if (result.getOverdueDays() > 0) {
			builder.append("So ngay tre: ").append(result.getOverdueDays()).append("\n");
			builder.append("Tien phat: ").append(result.getFine()).append("\n");
		}
		return builder.toString();
	}
}
