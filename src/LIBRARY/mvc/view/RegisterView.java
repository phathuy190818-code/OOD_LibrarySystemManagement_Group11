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
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

/**
 * Class RegisterView: View trong mo hinh MVC: tao giao dien Swing, doc input va hien thi ket qua.
 */
public class RegisterView extends JFrame {
	private JTextField idField;
	private JTextField nameField;
	private JTextField accountField;
	private JPasswordField passwordField;
	private JRadioButton emailRadio;
	private JRadioButton phoneRadio;
	private JRadioButton customerRoleRadio;
	private JRadioButton librarianRoleRadio;
	private JCheckBox agreedTermsCheckBox;
	private JButton registerButton;
	private JButton backToLoginButton;

	/**
	 * Constructor khoi tao doi tuong RegisterView va gan cac phu thuoc/du lieu ban dau.
	 */
	public RegisterView() {
		super("Dang ki");
		initComponents();
	}

	/**
	 * Tao va cau hinh thanh phan giao dien/doi tuong can dung.
	 */
	private void initComponents() {
		idField = new JTextField(20);
		nameField = new JTextField(20);
		accountField = new JTextField(20);
		passwordField = new JPasswordField(20);
		emailRadio = new JRadioButton("Email", true);
		phoneRadio = new JRadioButton("So dien thoai");
		customerRoleRadio = new JRadioButton("Nguoi dung", true);
		librarianRoleRadio = new JRadioButton("Thu thu");
		agreedTermsCheckBox = new JCheckBox("Dong y dieu khoan");
		registerButton = new JButton("Dang ki");
		backToLoginButton = new JButton("Quay lai dang nhap");

		ButtonGroup registerTypeGroup = new ButtonGroup();
		registerTypeGroup.add(emailRadio);
		registerTypeGroup.add(phoneRadio);

		ButtonGroup roleGroup = new ButtonGroup();
		roleGroup.add(customerRoleRadio);
		roleGroup.add(librarianRoleRadio);

		JPanel formPanel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(8, 8, 8, 8);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		addRow(formPanel, gbc, 0, "Id khach hang:", idField);
		addRow(formPanel, gbc, 1, "Ho ten:", nameField);
		addRow(formPanel, gbc, 2, "Email / so dien thoai:", accountField);
		addRow(formPanel, gbc, 3, "Mat khau:", passwordField);

		JPanel typePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		typePanel.add(emailRadio);
		typePanel.add(phoneRadio);
		addRow(formPanel, gbc, 4, "Kieu dang ki:", typePanel);

		JPanel rolePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		rolePanel.add(customerRoleRadio);
		rolePanel.add(librarianRoleRadio);
		addRow(formPanel, gbc, 5, "Vai tro:", rolePanel);
		addRow(formPanel, gbc, 6, "", agreedTermsCheckBox);

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttonPanel.add(backToLoginButton);
		buttonPanel.add(registerButton);

		add(formPanel, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(480, 330);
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
	public String getCustomerId() {
		return idField.getText().trim();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getCustomerName() {
		return nameField.getText().trim();
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getAccount() {
		return accountField.getText().trim();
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
	public RegisterType getRegisterType() {
		return phoneRadio.isSelected() ? RegisterType.PHONE : RegisterType.EMAIL;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public UserRole getUserRole() {
		return librarianRoleRadio.isSelected() ? UserRole.LIBRARIAN : UserRole.CUSTOMER;
	}

	/**
	 * Tra ve true/false de cho biet dieu kien dang kiem tra co dung khong.
	 */
	public boolean isAgreedTerms() {
		return agreedTermsCheckBox.isSelected();
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addRegisterListener(ActionListener listener) {
		registerButton.addActionListener(listener);
	}

	/**
	 * Gan listener cho nut/chuc nang tren giao dien de Controller bat su kien.
	 */
	public void addBackToLoginListener(ActionListener listener) {
		backToLoginButton.addActionListener(listener);
	}

	/**
	 * Xoa du lieu tren form de chuan bi cho thao tac moi.
	 */
	public void clearForm() {
		idField.setText("");
		nameField.setText("");
		accountField.setText("");
		passwordField.setText("");
		emailRadio.setSelected(true);
		customerRoleRadio.setSelected(true);
		agreedTermsCheckBox.setSelected(false);
	}

	/**
	 * Hien thi man hinh, thong bao hoac du lieu len giao dien.
	 */
	public void showMessage(String message) {
		JOptionPane.showMessageDialog(this, message);
	}
}
