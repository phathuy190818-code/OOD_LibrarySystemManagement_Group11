package LIBRARY.mvc.model;

import LIBRARY.strategy.*;

// Lop Context trong mau thiet ke Strategy
// Chiu trach nhiem quan ly va su dung chien luoc bao cao hien tai
public class ReportService {


	private ReportStrategy strategy;

	public ReportService() {
		super();
	}

	public ReportStrategy getStrategy() {
		return strategy;
	}

	// Thay doi loai bao cao trong luc chuong trinh dang chay
	// Co the chuyen giua BookReport va CustomerReport
	public void setStrategy(ReportStrategy strategy) {
		this.strategy = strategy;
	}

	// Goi chien luoc hien tai de tao bao cao
	// View se nhan chuoi ket qua va hien thi len giao dien Swing
	public String generateReport() {

		// Neu da chon mot chien luoc bao cao thi goi phuong thuc generateReport cua chien luoc do
		if (strategy != null) {
			return strategy.generateReport();
		}

		// Truong hop chua chon loai bao cao
		return "Chua chon loai bao cao.";
	}
}