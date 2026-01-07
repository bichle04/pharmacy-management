package qliHieuThuoc;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JCheckBox;

import java.sql.*;


public class Login extends JFrame {

	private JPanel contentPane;
	private JTextField txtUserName;
	private JPasswordField txtPassword;


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	public Login() {
		setTitle("Pharmacy");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 550, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbDN = new JLabel("Đăng Nhập");
		lbDN.setForeground(new Color(0, 191, 255));
		lbDN.setHorizontalAlignment(SwingConstants.CENTER);
		lbDN.setFont(new Font("Tahoma", Font.BOLD, 25));
		lbDN.setBounds(305, 33, 145, 31);
		contentPane.add(lbDN);
		
		JLabel img = new JLabel("");
		img.setHorizontalAlignment(SwingConstants.CENTER);
		img.setIcon(new ImageIcon(new ImageIcon(Login.class.getResource("assets/pharmacy.png")).getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH)));
		img.setBounds(10, 32, 198, 206);
		contentPane.add(img);
		
		JLabel lbUser = new JLabel("UserName");
		lbUser.setHorizontalAlignment(SwingConstants.LEFT);
		lbUser.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lbUser.setBounds(218, 85, 97, 25);
		contentPane.add(lbUser);
		
		txtUserName = new JTextField();
		txtUserName.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtUserName.setBounds(345, 85, 181, 25);
		contentPane.add(txtUserName);
		txtUserName.setColumns(10);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setHorizontalAlignment(SwingConstants.LEFT);
		lblPassword.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblPassword.setBounds(218, 137, 97, 25);
		contentPane.add(lblPassword);
		
		JLabel lbForget = new JLabel("Quên mật khẩu");
		lbForget.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				MainPass f = new MainPass();
				f.setVisible(true);
				f.setLocationRelativeTo(null);
				txtUserName.setText("");
				txtPassword.setText("");
				setVisible(false);
			}
		});
		lbForget.setFont(new Font("Tahoma", Font.ITALIC, 15));
		lbForget.setBounds(218, 172, 123, 25);
		contentPane.add(lbForget);
		
		JButton btDN = new JButton("Đăng nhập");
		btDN.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String username = txtUserName.getText();
				String password = txtPassword.getText();
				String chucVu = checkLogin(username,password);
				
				if(chucVu.equals("Quản lí")) {
					MainAdminql frame = new MainAdminql();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
					txtUserName.setText("");
					txtPassword.setText("");
					setVisible(false);
				} else if(chucVu.equals("Nhân viên")) {
					MainNhanVien frame = new MainNhanVien();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
					txtUserName.setText("");
					txtPassword.setText("");
					setVisible(false);
				}
				
			}

			private String checkLogin(String username, String password) {
				String chucVu = "";
				
				Connection connection;
				try {
					connection = DataHT.getConnection();
					String sql = "select MatKhau, ChucVu from Account where TenDangNhap = ?";
					PreparedStatement pre = connection.prepareStatement(sql);
					pre.setString(1, username);
					ResultSet rs = pre.executeQuery();
					if(rs.next()) {
						if(password.equals(rs.getString("MatKhau"))) {
							chucVu = rs.getString("ChucVu");
						} else {
							JOptionPane.showMessageDialog(null, "Sai mật khẩu");
						}
					} else {
						JOptionPane.showMessageDialog(null, "Vui lòng nhập đầy đủ thông tin");
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				return chucVu;
			}
		});
		btDN.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btDN.setBounds(240, 211, 136, 31);
		contentPane.add(btDN);
		
		JButton btDK = new JButton("Đăng ký");
		btDK.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				SignUp frame = new SignUp();
				frame.setVisible(true);
				frame.setLocationRelativeTo(null);
				txtUserName.setText("");
				txtPassword.setText("");
				setVisible(false);

			}
		});
		btDK.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btDK.setBounds(390, 211, 136, 31);
		contentPane.add(btDK);
		
		txtPassword = new JPasswordField();
		txtPassword.setBounds(345, 137, 181, 25);
		contentPane.add(txtPassword);
		
		final JCheckBox chckbxNewCheckBox = new JCheckBox("Hiện");
		chckbxNewCheckBox.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if(chckbxNewCheckBox.isSelected()) {
					txtPassword.setEchoChar((char)0);
				} else {
					txtPassword.setEchoChar('*');
				}
			}
		});
		chckbxNewCheckBox.setFont(new Font("Tahoma", Font.PLAIN, 16));
		chckbxNewCheckBox.setBounds(348, 173, 93, 21);
		contentPane.add(chckbxNewCheckBox); 
		
		JLabel lbCpr = new JLabel("© Bích - Diễm");
		lbCpr.setHorizontalAlignment(SwingConstants.CENTER);
		lbCpr.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lbCpr.setBounds(55, 233, 97, 25);
		contentPane.add(lbCpr);
	}
}
