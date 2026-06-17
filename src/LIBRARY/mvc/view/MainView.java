package LIBRARY.mvc.view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import LIBRARY.mvc.model.Book;
import LIBRARY.mvc.model.BookDetail;
import LIBRARY.mvc.model.BorrowHistory;
import LIBRARY.mvc.model.Customer;
import LIBRARY.mvc.model.User;
import LIBRARY.util.DateUtil;

/**
 * Class MainView: View trong mo hinh MVC: tao giao dien Swing, doc input va hien thi ket qua.
 */
public class MainView extends JFrame {
	private static final String HOME_CARD = "HOME";
	private static final String BORROW_CARD = "BORROW";
	private static final String RETURN_CARD = "RETURN";
	private static final String NOTIFICATION_CARD = "NOTIFICATION";
	private static final String DETAIL_CARD = "DETAIL";

	private CardLayout cardLayout;
	private JPanel mainPanel;
	private User currentUser;

	private JTextField searchField;
	private JComboBox<String> searchTypeBox;
	private JTable bookTable;
	private DefaultTableModel bookTableModel;
	private JButton searchButton;
	private JButton borrowFromHomeButton;
	private JButton reserveButton;
	private JButton detailButton;
	private JButton logoutButton;

	private JTable borrowTable;
	private DefaultTableModel borrowTableModel;
	private JTextField borrowDateField;
	private JTextField dueDateField;
	private JButton confirmBorrowButton;
	private JButton cancelBorrowButton;

	private JTable returnTable;
	private DefaultTableModel returnTableModel;
	private JTextField actualReturnDateField;
	private JButton confirmReturnButton;
	private JButton payFineButton;
	private JButton refreshReturnButton;
	private JButton returnBackButton;

	private JLabel detailTitleLabel;
	private JLabel detailIdLabel;
	private JLabel detailAuthorLabel;
	private JLabel detailCategoryLabel;
	private JLabel detailPriceLabel;
	private JLabel detailQuantityLabel;
	private JLabel detailStatusLabel;
	private JButton detailBorrowButton;
	private JButton detailReserveButton;
	private JButton detailBackButton;
	private JPanel notificationContentPanel;
	private JButton notificationRefreshButton;
	private boolean hasNotifications;

	/**
	 * Constructor khoi tao doi tuong MainView va gan cac phu thuoc/du lieu ban dau.
	 */
	public MainView() {
		super("He Thong Quan Ly Thu Vien");
		initComponents();
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private void initComponents() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(1000, 600);
		setLocationRelativeTo(null);

		setJMenuBar(createMenuBar());
		cardLayout = new CardLayout();
		mainPanel = new JPanel(cardLayout);
		mainPanel.add(createHomePanel(), HOME_CARD);
		mainPanel.add(createBorrowPanel(), BORROW_CARD);
		mainPanel.add(createReturnPanel(), RETURN_CARD);
		mainPanel.add(createNotificationPanel(), NOTIFICATION_CARD);
		mainPanel.add(createDetailPanel(), DETAIL_CARD);
		add(mainPanel);
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JMenuBar createMenuBar() {
		JMenuBar menuBar = new JMenuBar();
		JMenu menu = new JMenu("Chuc nang");

		JMenuItem homeItem = new JMenuItem("Trang chu");
		JMenuItem borrowItem = new JMenuItem("Muon sach");
		JMenuItem returnItem = new JMenuItem("Tra sach");
		JMenuItem notificationItem = new JMenuItem("Thong bao");
		JMenuItem logoutItem = new JMenuItem("Dang xuat");

		homeItem.addActionListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				showHomeCard();
			}
		});
		borrowItem.addActionListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				showBorrowCard();
			}
		});
		returnItem.addActionListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				showReturnCard();
			}
		});
		notificationItem.addActionListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				showNotificationCard();
			}
		});

		menu.add(homeItem);
		menu.add(borrowItem);
		menu.add(returnItem);
		menu.add(notificationItem);
		menu.addSeparator();
		menu.add(logoutItem);
		menuBar.add(menu);

		logoutButton = new JButton("Dang xuat");
		logoutItem.addActionListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				logoutButton.doClick();
			}
		});
		return menuBar;
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JPanel createHomePanel() {
		JPanel panel = new JPanel(new BorderLayout());

		JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		searchPanel.add(new JLabel("Tim kiem:"));
		searchField = new JTextField(28);
		searchPanel.add(searchField);
		searchTypeBox = new JComboBox<String>(new String[] { "Ten sach", "Tac gia", "The loai" });
		searchPanel.add(searchTypeBox);
		searchButton = new JButton("Tim");
		searchPanel.add(searchButton);
		panel.add(searchPanel, BorderLayout.NORTH);

		String[] columns = { "Ma sach", "Ten sach", "Tac gia", "The loai", "Tinh trang", "Gia sach" };
		bookTableModel = new DefaultTableModel(columns, 0) {
			/**
			 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
			 */
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		bookTable = new JTable(bookTableModel);
		bookTable.setRowHeight(26);
		panel.add(new JScrollPane(bookTable), BorderLayout.CENTER);

		JPanel buttonPanel = new JPanel();
		borrowFromHomeButton = new JButton("Muon sach");
		reserveButton = new JButton("Dat giu cho");
		detailButton = new JButton("Xem chi tiet");
		buttonPanel.add(borrowFromHomeButton);
		buttonPanel.add(reserveButton);
		buttonPanel.add(detailButton);
		panel.add(buttonPanel, BorderLayout.SOUTH);

		return panel;
	}

	// tao panel cho chuc nang muon sach
	private JPanel createBorrowPanel() {
		// panel o tren
		JPanel panel = new JPanel(new BorderLayout());
		JLabel title = new JLabel("PHIEU MUON SACH", SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 24));
		panel.add(title, BorderLayout.NORTH);

		//panel o giua
		JPanel centerPanel = new JPanel(new BorderLayout());
		JPanel infoPanel = new JPanel(new GridLayout(2, 2, 10, 10));
		infoPanel.setBorder(BorderFactory.createTitledBorder("Thong tin phieu muon"));
		borrowDateField = new JTextField(DateUtil.format(DateUtil.today()));
		dueDateField = new JTextField(DateUtil.format(DateUtil.addDays(DateUtil.today(), 14)));
		infoPanel.add(new JLabel("Ngay muon (yyyy-mm-dd):"));
		infoPanel.add(borrowDateField);
		infoPanel.add(new JLabel("Han tra (yyyy-mm-dd):"));
		infoPanel.add(dueDateField);

		String[] columns = { "STT", "Ma sach", "Ten sach", "Tac gia" };
		borrowTableModel = new DefaultTableModel(columns, 0) {
			/**
			 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
			 */
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		borrowTable = new JTable(borrowTableModel);
		borrowTable.setRowHeight(26);

		centerPanel.add(infoPanel, BorderLayout.NORTH);
		centerPanel.add(new JScrollPane(borrowTable), BorderLayout.CENTER);
		panel.add(centerPanel, BorderLayout.CENTER);

		//panel o cuoi
		JPanel bottomPanel = new JPanel(new BorderLayout());
		JPanel buttonPanel = new JPanel();
		confirmBorrowButton = new JButton("Xac nhan muon");
		cancelBorrowButton = new JButton("Huy");
		buttonPanel.add(confirmBorrowButton);
		buttonPanel.add(cancelBorrowButton);
		bottomPanel.add(buttonPanel, BorderLayout.CENTER);
		panel.add(bottomPanel, BorderLayout.SOUTH);

		cancelBorrowButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				showHomeCard();
			}
		});
		return panel;
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JPanel createReturnPanel() {
		JPanel panel = new JPanel(new BorderLayout());
		JLabel title = new JLabel("TRA SACH", SwingConstants.CENTER);
		title.setFont(new Font("Arial", Font.BOLD, 24));
		panel.add(title, BorderLayout.NORTH);

		String[] columns = { "STT", "Ma sach", "Ten sach", "Ngay muon", "Han tra", "Tien phat" };
		returnTableModel = new DefaultTableModel(columns, 0) {
			/**
			 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
			 */
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		returnTable = new JTable(returnTableModel);
		returnTable.setRowHeight(26);
		panel.add(new JScrollPane(returnTable), BorderLayout.CENTER);

		JPanel bottomPanel = new JPanel(new BorderLayout());
		JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		datePanel.add(new JLabel("Ngay tra thuc te (yyyy-mm-dd):"));
		actualReturnDateField = new JTextField(DateUtil.format(DateUtil.today()), 12);
		actualReturnDateField.setEditable(false);
		datePanel.add(actualReturnDateField);
		bottomPanel.add(datePanel, BorderLayout.NORTH);

		JPanel buttonPanel = new JPanel();
		confirmReturnButton = new JButton("Tra sach");
		payFineButton = new JButton("Thanh toan phat");
		refreshReturnButton = new JButton("Lam moi");
		returnBackButton = new JButton("Quay lai");
		buttonPanel.add(confirmReturnButton);
		buttonPanel.add(payFineButton);
		buttonPanel.add(refreshReturnButton);
		buttonPanel.add(returnBackButton);
		bottomPanel.add(buttonPanel, BorderLayout.CENTER);
		panel.add(bottomPanel, BorderLayout.SOUTH);

		returnBackButton.addActionListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				showHomeCard();
			}
		});
		return panel;
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JPanel createNotificationPanel() {
		JPanel panel = new JPanel(new BorderLayout());
		JLabel title = new JLabel("THONG BAO", SwingConstants.CENTER);
		title.setFont(new Font("Segoe UI", Font.BOLD, 24));
		title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
		panel.add(title, BorderLayout.NORTH);

		notificationContentPanel = new JPanel();
		notificationContentPanel.setLayout(new javax.swing.BoxLayout(notificationContentPanel, javax.swing.BoxLayout.Y_AXIS));
		panel.add(new JScrollPane(notificationContentPanel), BorderLayout.CENTER);
		clearNotifications();

		JPanel bottomPanel = new JPanel();
		JButton markReadButton = new JButton("Danh dau da doc");
		notificationRefreshButton = new JButton("Lam moi");
		JButton backButton = new JButton("Quay lai");
		bottomPanel.add(markReadButton);
		bottomPanel.add(notificationRefreshButton);
		bottomPanel.add(backButton);
		panel.add(bottomPanel, BorderLayout.SOUTH);

		markReadButton.addActionListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				clearNotifications();
			}
		});
		backButton.addActionListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				showHomeCard();
			}
		});
		return panel;
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JPanel createNotificationCard(String title, String time) {
		JPanel card = new JPanel(new BorderLayout());
		card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10),
				BorderFactory.createLineBorder(java.awt.Color.LIGHT_GRAY, 1, true)));
		JLabel titleLabel = new JLabel(title);
		titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
		JLabel timeLabel = new JLabel(time);
		timeLabel.setForeground(java.awt.Color.GRAY);
		card.add(titleLabel, BorderLayout.NORTH);
		card.add(timeLabel, BorderLayout.SOUTH);
		card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
		return card;
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private JPanel createDetailPanel() {
		JPanel panel = new JPanel(new BorderLayout(20, 20));
		panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		detailTitleLabel = new JLabel("", SwingConstants.CENTER);
		detailTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
		panel.add(detailTitleLabel, BorderLayout.NORTH);

		JPanel centerPanel = new JPanel(new BorderLayout(30, 10));
		JPanel imagePanel = new JPanel();
		imagePanel.setPreferredSize(new Dimension(250, 300));
		imagePanel.setBorder(BorderFactory.createTitledBorder("Anh bia sach"));
		JLabel imageLabel = new JLabel("BOOK");
		imageLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
		imagePanel.add(imageLabel);
		centerPanel.add(imagePanel, BorderLayout.WEST);

		JPanel infoPanel = new JPanel(new GridLayout(7, 2, 15, 15));
		infoPanel.setBorder(BorderFactory.createTitledBorder("Thong tin sach"));
		infoPanel.add(new JLabel("Ma sach:"));
		detailIdLabel = new JLabel();
		infoPanel.add(detailIdLabel);
		infoPanel.add(new JLabel("Tac gia:"));
		detailAuthorLabel = new JLabel();
		infoPanel.add(detailAuthorLabel);
		infoPanel.add(new JLabel("The loai:"));
		detailCategoryLabel = new JLabel();
		infoPanel.add(detailCategoryLabel);
		infoPanel.add(new JLabel("Gia sach:"));
		detailPriceLabel = new JLabel();
		infoPanel.add(detailPriceLabel);
		infoPanel.add(new JLabel("So luong con:"));
		detailQuantityLabel = new JLabel();
		infoPanel.add(detailQuantityLabel);
		infoPanel.add(new JLabel("Tinh trang:"));
		detailStatusLabel = new JLabel();
		infoPanel.add(detailStatusLabel);
		infoPanel.add(new JLabel("Ghi chu:"));
		infoPanel.add(new JLabel("Du lieu tu he thong thu vien"));
		centerPanel.add(infoPanel, BorderLayout.CENTER);

		panel.add(centerPanel, BorderLayout.CENTER);

		JPanel buttonPanel = new JPanel();
		detailBorrowButton = new JButton("Muon sach");
		detailReserveButton = new JButton("Dat giu cho");
		detailBackButton = new JButton("Quay lai");
		buttonPanel.add(detailBorrowButton);
		buttonPanel.add(detailReserveButton);
		buttonPanel.add(detailBackButton);
		panel.add(buttonPanel, BorderLayout.SOUTH);

		detailBackButton.addActionListener(new ActionListener() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void actionPerformed(ActionEvent e) {
				showHomeCard();
			}
		});
		return panel;
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showUser(User user) {
		this.currentUser = user;
		clearNotifications();
		setTitle(user == null ? "He Thong Quan Ly Thu Vien" : "He Thong Quan Ly Thu Vien - " + user.getName());
		showHomeCard();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public User getCurrentUser() {
		return currentUser;
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showBooks(List<Book> books) {
		bookTableModel.setRowCount(0);
		for (int i = 0; i < books.size(); i++) {
			Book book = books.get(i);
			bookTableModel.addRow(new Object[] { book.getIdBook(), book.getTitle(), book.getAuthor(), book.getCategory(),
					book.isStatus() ? "Con sach" : "Dang muon", formatMoney(book.getPrice()) });
		}
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showBorrowedBooks(List<BorrowHistory> histories, Customer customer) {
		returnTableModel.setRowCount(0);
		int index = 1;
		for (int i = 0; i < histories.size(); i++) {
			BorrowHistory history = histories.get(i);
			if (history.getCustomer() != customer) {
				continue;
			}
			if(history.isReturned() && !history.isViolationRecord()) {
				continue;
			}
			returnTableModel.addRow(new Object[] { index++, history.getBook().getIdBook(), history.getBook().getTitle(),
					DateUtil.format(history.getBorrowDate()), DateUtil.format(history.getDueDate()), 
					formatMoney(history.getFineAmount()) });
		}
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showSelectedBookInBorrowPanel() {
		BookRow row = getSelectedBookRow();
		if (row == null) {
			showMessage("Vui long chon sach!");
			return;
		}
		borrowTableModel.setRowCount(0);
		borrowTableModel.addRow(new Object[] { 1, row.id, row.title, row.author });
		showBorrowCard();
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showBookDetail(BookDetail detail, Book fallbackBook) {
		if (detail == null && fallbackBook == null) {
			showMessage("Khong co du lieu sach!");
			return;
		}

		String id = detail != null ? detail.getId() : fallbackBook.getIdBook();
		String title = detail != null ? detail.getTitle() : fallbackBook.getTitle();
		String author = detail != null ? detail.getAuthor() : fallbackBook.getAuthor();
		String category = detail != null ? detail.getCategory() : fallbackBook.getCategory();
		double price = detail != null ? detail.getPrice() : fallbackBook.getPrice();
		int quantity = detail != null ? detail.getQuantity() : (fallbackBook.isStatus() ? 1 : 0);

		detailIdLabel.setText(id);
		detailTitleLabel.setText(title);
		detailAuthorLabel.setText(author);
		detailCategoryLabel.setText(category);
		detailPriceLabel.setText(formatMoney(price));
		detailQuantityLabel.setText(String.valueOf(quantity));
		detailStatusLabel.setText(quantity > 0 ? "Con sach" : "Het sach");
		showDetailCard();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getSearchKeyword() {
		return searchField.getText().trim();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getSearchType() {
		return searchTypeBox.getSelectedItem().toString();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getSelectedBookId() {
		BookRow row = getSelectedBookRow();
		return row == null ? "" : row.id;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getBorrowDate() {
		return borrowDateField.getText().trim();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getDueDate() {
		return dueDateField.getText().trim();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getActualReturnDate() {
		return actualReturnDateField.getText().trim();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getSelectedReturnBookId() {
		int row = returnTable.getSelectedRow();
		if (row == -1) {
			return "";
		}
		return returnTable.getValueAt(row, 1).toString();
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showHomeCard() {
		cardLayout.show(mainPanel, HOME_CARD);
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showBorrowCard() {
		cardLayout.show(mainPanel, BORROW_CARD);
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showReturnCard() {
		actualReturnDateField.setText(DateUtil.format(DateUtil.today()));
		cardLayout.show(mainPanel, RETURN_CARD);
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showNotificationCard() {
		cardLayout.show(mainPanel, NOTIFICATION_CARD);
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showDetailCard() {
		cardLayout.show(mainPanel, DETAIL_CARD);
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message);
	}

	/**
	 * Xoa du lieu tren form de chuan bi cho thao tac moi.
	 */
	public void clearNotifications() {
		hasNotifications = false;
		notificationContentPanel.removeAll();
		notificationContentPanel.add(createNotificationCard("Chua co thong bao moi.", "He thong"));
		refreshNotificationPanel();
	}
	public void addPayFineListener(ActionListener listener) {
		payFineButton.addActionListener(listener);
	}

	/**
	 * Them du lieu hoac doi tuong moi vao danh sach/bo quan ly.
	 */
	public void addNotification(String message, String time) {
		Runnable updateTask = new Runnable() {
			/**
			 * Ham callback duoc Swing goi khi su kien xay ra.
			 */
			@Override
			public void run() {
				if (!hasNotifications) {
					notificationContentPanel.removeAll();
					hasNotifications = true;
				}
				notificationContentPanel.add(createNotificationCard(message, time));
				refreshNotificationPanel();
			}
		};
		if (SwingUtilities.isEventDispatchThread()) {
			updateTask.run();
		} else {
			SwingUtilities.invokeLater(updateTask);
		}
	}

	/**
	 * Tai lai du lieu moi nhat tu Model len View.
	 */
	private void refreshNotificationPanel() {
		notificationContentPanel.revalidate();
		notificationContentPanel.repaint();
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addSearchListener(ActionListener listener) {
		searchButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addBorrowListener(ActionListener listener) {
		borrowFromHomeButton.addActionListener(listener);
		detailBorrowButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addConfirmBorrowListener(ActionListener listener) {
		confirmBorrowButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addReserveListener(ActionListener listener) {
		reserveButton.addActionListener(listener);
		detailReserveButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addDetailListener(ActionListener listener) {
		detailButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addConfirmReturnListener(ActionListener listener) {
		confirmReturnButton.addActionListener(listener);
	}
	
	public void addReturnRefreshListener(ActionListener listener) {
		refreshReturnButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addNotificationRefreshListener(ActionListener listener) {
		notificationRefreshButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addLogoutListener(ActionListener listener) {
		logoutButton.addActionListener(listener);
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	private BookRow getSelectedBookRow() {
		int row = bookTable.getSelectedRow();
		if (row == -1) {
			return null;
		}
		int modelRow = bookTable.convertRowIndexToModel(row);
		return new BookRow(bookTableModel.getValueAt(modelRow, 0).toString(),
				bookTableModel.getValueAt(modelRow, 1).toString(), bookTableModel.getValueAt(modelRow, 2).toString());
	}

	/**
	 * Chuyen doi dinh dang du lieu giua chuoi va kieu can xu ly.
	 */
	private String formatMoney(double amount) {
		if (amount <= 0) {
			return "0 VND";
		}
		return String.format("%,.0f VND", amount);
	}

	private static class BookRow {
		private String id;
		private String title;
		private String author;

		private BookRow(String id, String title, String author) {
			this.id = id;
			this.title = title;
			this.author = author;
		}
	}
}
