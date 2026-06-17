package LIBRARY.mvc.model;

import LIBRARY.strategy.*;

/**
 * Class ReportService: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class ReportService {
	private ReportStrategy strategy;

	/**
	 * Constructor khoi tao doi tuong ReportService va gan cac phu thuoc/du lieu ban dau.
	 */
	public ReportService() {
		super();

	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public ReportStrategy getStrategy() {
		return strategy;
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setStrategy(ReportStrategy strategy) {
		this.strategy = strategy;
	}

	// Strategy tao noi dung bao cao, View se hien thi bang hop thoai Swing.
	public String generateReport() {
		if (strategy != null) {
			return strategy.generateReport();
		}
		return "Chua chon loai bao cao.";
	}

}
