package LIBRARY.command;

// Lop trung gian chiu trach nhiem goi thuc thi lenh.
public class CommandInvoker {

	// Nhan vao mot lenh Command va thuc thi lenh do.
	public boolean run(Command command) {

		// Neu lenh khong ton tai thi khong the thuc hien.
		if (command == null) {
			return false;
		}

		// Goi phuong thuc execute cua lenh.
		return command.execute();
	}
}