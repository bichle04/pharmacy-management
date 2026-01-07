package qliHieuThuoc;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JPasswordField;
import javax.swing.JCheckBox;

import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.EventQueue;

import java.sql.*;
import java.awt.Color;


public class MainPass extends JFrame {

	private JPanel contentPane;
	private JTextField tfQues;
	private JTextField txtUserName;
	private JLabel lblMtKhuMi;
	private JLabel lblNewLabel_1;
	private JPasswordField newPass;
	private JPasswordField checkNewPass;
	private JButton btFind;
	private JPasswordField tfAns;


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainPass frame = new MainPass();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public MainPass() {
		setTitle("Quên mật khẩu");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 491, 430);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Quên mật khẩu");
		lblNewLabel.setForeground(new Color(0, 128, 0));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(140, 10, 202, 45);
		contentPane.add(lblNewLabel);
		
		JLabel lb1 = new JLabel("Username");
		lb1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lb1.setHorizontalAlignment(SwingConstants.LEFT);
		lb1.setBounds(20, 69, 98, 31);
		contentPane.add(lb1);
		
		JLabel lbQues = new JLabel("Câu hỏi bảo mật");
		lbQues.setHorizontalAlignment(SwingConstants.LEFT);
		lbQues.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lbQues.setBounds(20, 119, 147, 25);
		contentPane.add(lbQues);
		
		JLabel lbAns = new JLabel("Trả lời");
		lbAns.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lbAns.setHorizontalAlignment(SwingConstants.LEFT);
		lbAns.setBounds(20, 169, 123, 25);
		contentPane.add(lbAns);
		
		txtUserName = new JTextField();
		txtUserName.setFont(new Font("Tahoma", Font.PLAIN, 17));
		txtUserName.setColumns(10);
		txtUserName.setBounds(174, 68, 245, 26);
		contentPane.add(txtUserName);
		
		lblMtKhuMi = new JLabel("Mật khẩu mới");
		lblMtKhuMi.setHorizontalAlignment(SwingConstants.LEFT);
		lblMtKhuMi.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblMtKhuMi.setBounds(20, 219, 123, 25);
		contentPane.add(lblMtKhuMi);
		
		lblNewLabel_1 = new JLabel("Nhập lại mật khẩu");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(20, 269, 147, 25);
		contentPane.add(lblNewLabel_1);
		
		JButton btCheck = new JButton("Xác Nhận");
		btCheck.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String username = txtUserName.getText();
				String newPassword = newPass.getText();
				String ques = tfQues.getText();
				String ans = tfAns.getText();
				
				Connection connection;
				try {
					connection = DataHT.getConnection();
					Statement st = connection.createStatement();
					ResultSet rs = st.executeQuery("select * from Account where TenDangNhap = '" + username + "' and Ans = '" + ans + "'");
					if(rs.next()) {
						st.executeUpdate("update Account set MatKhau = '" + newPassword + "' where TenDangNhap = '" + username + "' and Ans = '" + ans + "'");
						JOptionPane.showMessageDialog(null, "Đổi mật khẩu thành công");
						setVisible(false);
						Login frame = new Login();
						frame.setVisible(true);
						frame.setLocationRelativeTo(null);
					} else {
						JOptionPane.showMessageDialog(null, "Vui lòng nhập lại đúng Username hoặc Câu trả lời");
					} 
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "Error in Connection");
				}	
			}
		});
		btCheck.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btCheck.setBounds(115, 347, 120, 36);
		contentPane.add(btCheck);
		
		newPass = new JPasswordField();
		newPass.setFont(new Font("Tahoma", Font.PLAIN, 17));
		newPass.setBounds(174, 218, 245, 26);
		contentPane.add(newPass);
		
		JButton btCancel = new JButton("Cancel");
		btCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				Login frame = new Login();
				frame.setVisible(true);
				frame.setLocationRelativeTo(null);
			}
		});
		btCancel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btCancel.setBounds(270, 347, 103, 36);
		contentPane.add(btCancel);
		
		checkNewPass = new JPasswordField();
		checkNewPass.setFont(new Font("Tahoma", Font.PLAIN, 17));
		checkNewPass.setBounds(174, 268, 245, 26);
		contentPane.add(checkNewPass);
		
		final JCheckBox chckbxNewCheckBox = new JCheckBox("Hiện");
		chckbxNewCheckBox.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if(chckbxNewCheckBox.isSelected()) {
					tfAns.setEchoChar((char)0);
					newPass.setEchoChar((char)0);
					checkNewPass.setEchoChar((char)0);
				} else {
					tfAns.setEchoChar('*');
					newPass.setEchoChar('*');
					checkNewPass.setEchoChar('*');
				}
			}
		});
		chckbxNewCheckBox.setFont(new Font("Tahoma", Font.PLAIN, 16));
		chckbxNewCheckBox.setBounds(174, 309, 156, 21);
		contentPane.add(chckbxNewCheckBox);
		
		tfQues = new JTextField();
		tfQues.setEditable(false);
		tfQues.setHorizontalAlignment(SwingConstants.CENTER);
		tfQues.setFont(new Font("Tahoma", Font.PLAIN, 17));
		tfQues.setColumns(10);
		tfQues.setBounds(174, 118, 245, 26);
		contentPane.add(tfQues);
		
		btFind = new JButton("");
		btFind.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String username = txtUserName.getText();
				
				Connection connection;
				try {
					connection = DataHT.getConnection();
					String sql = "select Ques from Account where TenDangNhap = ?";
					PreparedStatement pre = connection.prepareStatement(sql);
					pre.setString(1, username);
					ResultSet rs = pre.executeQuery();
					if(rs.next()) {
						tfQues.setText(rs.getString(1));
					} else {
						JOptionPane.showMessageDialog(null, "Vui lòng nhập đúng Username");
						connection.close();
						rs.close();	
					}
				} catch (Exception ex) {}
			}
			
		});
		btFind.setIcon(new ImageIcon(new ImageIcon(MainPass.class.getResource("assets/recruitment.png")).getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH)));
		btFind.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btFind.setBounds(421, 62, 36, 36);
		contentPane.add(btFind);
		
		tfAns = new JPasswordField();
		tfAns.setFont(new Font("Tahoma", Font.PLAIN, 17));
		tfAns.setBounds(174, 169, 245, 26);
		contentPane.add(tfAns);
	}

}
