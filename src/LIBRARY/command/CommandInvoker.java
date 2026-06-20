package LIBRARY.command;

import java.util.*;

// Lop trung gian chiu trach nhiem goi thuc thi lenh.
public class CommandInvoker {
	private Stack<Command> history;

	public CommandInvoker() {
		super();
		this.history = new Stack<Command>();
	}

	// Nhan vao mot lenh Command va thuc thi lenh do.
	public boolean run(Command command) {

		// Neu lenh khong ton tai thi khong the thuc hien.
		if (command == null) {
			return false;
		}

		// Goi phuong thuc execute cua lenh.
		boolean result = command.execute();
		if (result) {
			history.push(command);
		}
		return result;
	}

	public boolean undo() {
		Command command = history.pop();
		return command.undo();
	}
}