package LIBRARY.strategy;

import LIBRARY.mvc.model.*;

import java.util.*;

public class CustomerReport implements ReportStrategy {


	private LibraryDatabase database;

	public CustomerReport(LibraryDatabase database) {
		super();
		this.database = database;
	}

	@Override
	public String generateReport() {

		// Chuoi ket qua se duoc hien thi len giao dien
		String result = "DANH SACH KHACH HANG VI PHAM\n";

		// Lay toan bo danh sach khach hang trong he thong
		List<Customer> customers = database.getCustomers();

		// Danh dau xem co tim thay khach hang vi pham hay khong
		boolean found = false;

		// Duyet tung khach hang trong danh sach
		for (int i = 0; i < customers.size(); i++) {
			Customer customer = customers.get(i);

			// Neu khach hang dang bi danh dau vi pham thi them vao bao cao
			if (customer.isViolation()) {
				result = result + customer.toString() + "\n";
				found = true;
			}
		}

		// Neu khong tim thay khach hang vi pham nao thi hien thi thong bao
		if (found == false) {
			result = result + "Khong co khach hang vi pham\n";
		}

		// Tra ve ket qua thong ke cho giao dien hien thi
		return result;
	}
}