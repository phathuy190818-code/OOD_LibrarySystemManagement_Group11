package LIBRARY.mvc.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Class ReturnBookView: View trong mo hinh MVC: tao giao dien Swing, doc input va hien thi ket qua.
 */
public class ReturnBookView extends JFrame {
	private JTextField bookIdField;
	private JTextField actualReturnDateField;
	private JTextArea resultArea;
	private JButton returnBookButton;
	private JButton backButton;

	/**
	 * Constructor khoi tao doi tuong ReturnBookView va gan cac phu thuoc/du lieu ban dau.
	 */
	public ReturnBookView() {
		super("Tra sach");
		initComponents();
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private void initComponents() {
		bookIdField = new JTextField(20);
		actualReturnDateField = new JTextField(20);
		resultArea = new JTextArea(8, 36);
		resultArea.setEditable(false);
		returnBookButton = new JButton("Tra sach");
		backButton = new JButton("Quay lai");

		JPanel formPanel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		addRow(formPanel, gbc, 0, "Id sach:", bookIdField);
		addRow(formPanel, gbc, 1, "Ngay tra (yyyy-mm-dd):", actualReturnDateField);

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttonPanel.add(backButton);
		buttonPanel.add(returnBookButton);

		add(formPanel, BorderLayout.NORTH);
		add(resultArea, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(480, 300);
		setLocationRelativeTo(null);
	}

	/**
	 * Them du lieu hoac doi tuong moi vao danh sach/bo quan ly.
	 */
	private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, java.awt.Component component) {
		gbc.gridx = 0;
		gbc.gridy = row;
		gbc.weightx = 0;
		panel.add(new JLabel(label), gbc);

		gbc.gridx = 1;
		gbc.weightx = 1;
		panel.add(component, gbc);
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
	public String getActualReturnDate() {
		return actualReturnDateField.getText().trim();
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showResult(String message) {
		resultArea.setText(message);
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
	public void clearForm() {
		bookIdField.setText("");
		actualReturnDateField.setText("");
		resultArea.setText("");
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
	public void addBackListener(ActionListener listener) {
		backButton.addActionListener(listener);
	}
}
