package LIBRARY.command;

// Interface Command khai bao hanh dong chung cho cac lenh.
// Moi lenh cu the se cai dat phuong thuc execute().
public interface Command {

	// Thuc thi lenh va tra ve ket qua thanh cong hay that bai.
	public boolean execute();

	public boolean undo();
}