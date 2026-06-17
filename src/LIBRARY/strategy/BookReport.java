package LIBRARY.strategy;

import LIBRARY.mvc.model.*;

import java.util.*;

public class BookReport implements ReportStrategy {


	private LibraryDatabase database;

	public BookReport(LibraryDatabase database) {
		super();
		this.database = database;
	}

	@Override
	public String generateReport() {

		// Chuoi ket qua se duoc hien thi len giao dien
		String result = "DANH SACH SACH DANG DUOC MUON\n";

		// Lay toan bo lich su muon sach trong he thong.
		List<BorrowHistory> histories = database.getHistories();

		// Danh dau xem co tim thay sach dang duoc muon hay khong
		boolean found = false;

		// Duyet tung lich su muon sach.
		for (int i = 0; i < histories.size(); i++) {
		BorrowHistory history = histories.get(i);

			// Neu sach chua duoc tra thi sach van dang duoc muon
			if (history.isReturned() == false) {

				// Them thong tin lich su muon vao bao cao
				result = result + history.toString() + "\n";
				found = true;
			}
		}

		// Neu khong co sach nao dang duoc muon thi hien thi thong bao
		if (found == false) {
			result = result + "Khong co sach dang duoc muon\n";
		}

		// Tra ve ket qua thong ke
		return result;
	}
}