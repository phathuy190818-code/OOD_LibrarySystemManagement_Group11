package LIBRARY.mvc.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.BorrowHistory;
import LIBRARY.mvc.model.Customer;
import LIBRARY.mvc.model.User;
import LIBRARY.util.DateUtil;

/**
 * Class LibrarianView: View trong mo hinh MVC: tao giao dien Swing, doc input va hien thi ket qua.
 */
public class LibrarianView extends JFrame {
	private JLabel welcomeLabel;
	private JTextField bookIdField;
	private JTextField titleField;
	private JTextField authorField;
	private JTextField categoryField;
	private JTextField priceField;
	private JTextField quantityField;
	private JTextField borrowBookIdField;
	private JTextField customerIdField;
	private JTextField borrowDaysField;
	private JTextField returnBookIdField;

	private JButton addBookButton;
	private JButton borrowBookButton;
	private JButton returnBookButton;
	private JButton removeBookButton;
	private JButton customerReportButton;
	private JButton bookReportButton;
	private JButton refreshButton;
	private JButton logoutButton;

	private DefaultTableModel bookModel;
	private DefaultTableModel customerModel;
	private DefaultTableModel historyModel;

	/**
	 * Constructor khoi tao doi tuong LibrarianView va gan cac phu thuoc/du lieu ban dau.
	 */
	public LibrarianView() {
		super("Library Management - Thu thu");
		initComponents();
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private void initComponents() {
		setSize(1150, 700);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		add(buildHeaderPanel(), BorderLayout.NORTH);
		add(buildCenterPanel(), BorderLayout.CENTER);
		add(buildBottomPanel(), BorderLayout.SOUTH);
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JPanel buildHeaderPanel() {
		JPanel wrapper = new JPanel(new BorderLayout());
		wrapper.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

		welcomeLabel = new JLabel("Thu thu");
		logoutButton = new JButton("Dang xuat");
		JPanel titlePanel = new JPanel(new BorderLayout());
		titlePanel.add(welcomeLabel, BorderLayout.WEST);
		titlePanel.add(logoutButton, BorderLayout.EAST);
		wrapper.add(titlePanel, BorderLayout.NORTH);

		JPanel actionPanel = new JPanel(new GridLayout(2, 1, 5, 5));
		actionPanel.add(buildAddBookPanel());
		actionPanel.add(buildBorrowReturnPanel());
		wrapper.add(actionPanel, BorderLayout.CENTER);
		return wrapper;
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JPanel buildAddBookPanel() {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panel.setBorder(BorderFactory.createTitledBorder("Them sach"));

		bookIdField = new JTextField(8);
		titleField = new JTextField(12);
		authorField = new JTextField(12);
		categoryField = new JTextField(10);
		priceField = new JTextField(8);
		quantityField = new JTextField(5);
		addBookButton = new JButton("Them");

		panel.add(new JLabel("Ma:"));
		panel.add(bookIdField);
		panel.add(new JLabel("Ten:"));
		panel.add(titleField);
		panel.add(new JLabel("Tac gia:"));
		panel.add(authorField);
		panel.add(new JLabel("The loai:"));
		panel.add(categoryField);
		panel.add(new JLabel("Gia:"));
		panel.add(priceField);
		panel.add(new JLabel("So luong:"));
		panel.add(quantityField);
		panel.add(addBookButton);
		return panel;
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JPanel buildBorrowReturnPanel() {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panel.setBorder(BorderFactory.createTitledBorder("Muon / Tra sach"));

		borrowBookIdField = new JTextField(8);
		customerIdField = new JTextField(8);
		borrowDaysField = new JTextField(5);
		returnBookIdField = new JTextField(8);
		borrowBookButton = new JButton("Muon");
		returnBookButton = new JButton("Tra");

		panel.add(new JLabel("Ma sach muon:"));
		panel.add(borrowBookIdField);
		panel.add(new JLabel("Ma KH:"));
		panel.add(customerIdField);
		panel.add(new JLabel("So ngay muon:"));
		panel.add(borrowDaysField);
		panel.add(borrowBookButton);
		panel.add(new JLabel("Ma sach tra:"));
		panel.add(returnBookIdField);
		panel.add(returnBookButton);
		return panel;
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JTabbedPane buildCenterPanel() {
		JTabbedPane tabs = new JTabbedPane();

		bookModel = new DefaultTableModel(new Object[] { "Ma sach", "Ten sach", "Tac gia", "The loai", "Trang thai" },
				0) {
			
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		customerModel = new DefaultTableModel(new Object[] { "Ma KH", "Ten KH", "Email", "SDT", "Vi pham" }, 0) {
			
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		historyModel = new DefaultTableModel(
				new Object[] { "Khach hang", "Sach", "Ngay muon", "Han tra", "Da tra", "Tre han" }, 0) {
			
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		tabs.addTab("Danh sach sach", new JScrollPane(new JTable(bookModel)));
		tabs.addTab("Danh sach khach hang", new JScrollPane(new JTable(customerModel)));
		tabs.addTab("Lich su muon", new JScrollPane(new JTable(historyModel)));
		return tabs;
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JPanel buildBottomPanel() {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

		removeBookButton = new JButton("Xoa sach");
		customerReportButton = new JButton("Thong ke KH vi pham");
		bookReportButton = new JButton("Thong ke sach dang muon");
		refreshButton = new JButton("Lam moi");

		panel.add(removeBookButton);
		panel.add(customerReportButton);
		panel.add(bookReportButton);
		panel.add(refreshButton);
		return panel;
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showUser(User user) {
		if (user == null) {
			welcomeLabel.setText("Thu thu");
		} else {
			welcomeLabel.setText("Xin chao thu thu " + user.getName());
		}
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getBookId() {
		return bookIdField.getText().trim();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getTitleText() {
		return titleField.getText().trim();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getAuthor() {
		return authorField.getText().trim();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getCategory() {
		return categoryField.getText().trim();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public double getPrice() {
		/**
		 * Khai bao hop dong/phuong thuc parseDoubleSafe ma class trien khai phai dinh nghia.
		 */
		return parseDoubleSafe(priceField.getText().trim(), 0);
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public int getQuantity() {
		/**
		 * Khai bao hop dong/phuong thuc parseIntSafe ma class trien khai phai dinh nghia.
		 */
		return parseIntSafe(quantityField.getText().trim(), 1);
	}

	
	public String getBorrowBookId() {
		return borrowBookIdField.getText().trim(); //trim() dung de xoa khoang trang o dau va cuoi chuoi
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getCustomerId() {
		return customerIdField.getText().trim();
	}

	//tra ve so ngay muon
	public int getBorrowDays() {
		return parseIntSafe(borrowDaysField.getText().trim(), 7);
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getReturnBookId() {
		return returnBookIdField.getText().trim();
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	public String askRemoveBookId() {
		String id = JOptionPane.showInputDialog(this, "Nhap ma sach can xoa:");
		return id == null ? "" : id.trim();
	}

	/**
	 * Tai lai du lieu moi nhat tu Model len View.
	 */
	public void refreshBooks(List<Book> books) {
		bookModel.setRowCount(0);
		for (int i = 0; i < books.size(); i++) {
			Book book = books.get(i);
			bookModel.addRow(new Object[] { book.getIdBook(), book.getTitle(), book.getAuthor(), book.getCategory(),
					book.isStatus() ? "Con sach" : "Dang muon" });
		}
	}

	/**
	 * Tai lai du lieu moi nhat tu Model len View.
	 */
	public void refreshCustomers(List<Customer> customers) {
		customerModel.setRowCount(0);
		for (int i = 0; i < customers.size(); i++) {
			Customer customer = customers.get(i);
			customerModel.addRow(new Object[] { customer.getId(), customer.getName(), customer.getEmail(),
					customer.getPhoneNumber(), customer.isViolation() ? "Co" : "Khong" });
		}
	}

	/**
	 * Tai lai du lieu moi nhat tu Model len View.
	 */
	public void refreshHistories(List<BorrowHistory> histories) {
		historyModel.setRowCount(0);
		for (int i = 0; i < histories.size(); i++) {
			BorrowHistory history = histories.get(i);
			historyModel.addRow(new Object[] { history.getCustomer().getName(), history.getBook().getTitle(),
					DateUtil.format(history.getBorrowDate()), DateUtil.format(history.getDueDate()),
					history.isReturned() ? "Co" : "Khong", history.isLate() ? "Co" : "Khong" });
		}
	}

	/**
	 * Xoa du lieu tren form de chuan bi cho thao tac moi.
	 */
	public void clearBookForm() {
		bookIdField.setText("");
		titleField.setText("");
		authorField.setText("");
		categoryField.setText("");
		priceField.setText("");
		quantityField.setText("");
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message);
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showReport(String report) {
		JTextArea area = new JTextArea(report, 15, 45);
		area.setEditable(false);
		area.setLineWrap(true);
		area.setWrapStyleWord(true);
		JOptionPane.showMessageDialog(this, new JScrollPane(area), "Bao cao", JOptionPane.INFORMATION_MESSAGE);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addAddBookListener(ActionListener listener) {
		addBookButton.addActionListener(listener);
	}

	
	public void addBorrowBookListener(ActionListener listener) {
		borrowBookButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addReturnBookListener(ActionListener listener) {
		returnBookButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addRemoveBookListener(ActionListener listener) {
		removeBookButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addCustomerReportListener(ActionListener listener) {
		customerReportButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addBookReportListener(ActionListener listener) {
		bookReportButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addRefreshListener(ActionListener listener) {
		refreshButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addLogoutListener(ActionListener listener) {
		logoutButton.addActionListener(listener);
	}

	/**
	 * Chuyen doi dinh dang du lieu giua chuoi va kieu can xu ly.
	 */
	private int parseIntSafe(String text, int defaultValue) {
		try {
			return Integer.parseInt(text);
		} catch (Exception e) {
			return defaultValue;
		}
	}

	/**
	 * Chuyen doi dinh dang du lieu giua chuoi va kieu can xu ly.
	 */
	private double parseDoubleSafe(String text, double defaultValue) {
		try {
			return Double.parseDouble(text);
		} catch (Exception e) {
			return defaultValue;
		}
	}
}
