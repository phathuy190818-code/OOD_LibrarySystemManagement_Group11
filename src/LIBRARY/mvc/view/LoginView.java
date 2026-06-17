package LIBRARY.mvc.view;

import LIBRARY.factory.*;
import LIBRARY.mvc.model.*;
import LIBRARY.strategy.*;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

/**
 * Class LoginView: View trong mo hinh MVC: tao giao dien Swing, doc input va hien thi ket qua.
 */
public class LoginView extends JFrame {
	private JTextField accountField;
	private JPasswordField passwordField;
	private JRadioButton emailRadio;
	private JRadioButton phoneRadio;
	private JButton loginButton;
	private JButton openRegisterButton;

	/**
	 * Constructor khoi tao doi tuong LoginView va gan cac phu thuoc/du lieu ban dau.
	 */
	public LoginView() {
		super("Dang nhap");
		initComponents();
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private void initComponents() {
		accountField = new JTextField(20);
		passwordField = new JPasswordField(20);
		emailRadio = new JRadioButton("Email", true);
		phoneRadio = new JRadioButton("So dien thoai");
		loginButton = new JButton("Dang nhap");
		openRegisterButton = new JButton("Dang ki tai khoan");

		ButtonGroup loginTypeGroup = new ButtonGroup();
		loginTypeGroup.add(emailRadio);
		loginTypeGroup.add(phoneRadio);

		JPanel formPanel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		addRow(formPanel, gbc, 0, "Tai khoan:", accountField);
		addRow(formPanel, gbc, 1, "Mat khau:", passwordField);

		JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		typePanel.add(emailRadio);
		typePanel.add(phoneRadio);
		addRow(formPanel, gbc, 2, "Kieu dang nhap:", typePanel);

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttonPanel.add(openRegisterButton);
		buttonPanel.add(loginButton);

		add(formPanel, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(420, 230);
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
	public String getAccount() {
		return accountField.getText().trim();
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setAccount(String account) {
		accountField.setText(account == null ? "" : account.trim());
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getPassword() {
		/**
		 * Khai bao hop dong/phuong thuc String ma class trien khai phai dinh nghia.
		 */
		return new String(passwordField.getPassword());
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public LoginType getLoginType() {
		return phoneRadio.isSelected() ? LoginType.PHONE : LoginType.EMAIL;
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setLoginType(LoginType type) {
		if (type == LoginType.PHONE) {
			phoneRadio.setSelected(true);
		} else {
			emailRadio.setSelected(true);
		}
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addLoginListener(ActionListener listener) {
		loginButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addOpenRegisterListener(ActionListener listener) {
		openRegisterButton.addActionListener(listener);
	}

	/**
	 * Xoa du lieu tren form de chuan bi cho thao tac moi.
	 */
	public void clearForm() {
		accountField.setText("");
		passwordField.setText("");
		emailRadio.setSelected(true);
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message);
	}
}
