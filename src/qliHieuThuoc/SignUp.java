package qliHieuThuoc;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JToggleButton;
import javax.swing.JScrollBar;
import javax.swing.JProgressBar;
import javax.swing.JSeparator;
import java.awt.Color;

public class SignUp extends JFrame {

	private JPanel contentPane;
	private JTextField tfUser;
	private JPasswordField tfPass;
	private JPasswordField tfConfirmPass;
	private JComboBox comboBoxChucVu;
	private JTextField txtQues;
	private JTextField txtAns;


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SignUp frame = new SignUp();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public SignUp() {
		setTitle("Đăng kí");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 835, 380);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		comboBoxChucVu = new JComboBox();
		comboBoxChucVu.setFont(new Font("Tahoma", Font.PLAIN, 17));
		comboBoxChucVu.setModel(new DefaultComboBoxModel(new String[] {"Quản lí", "Nhân viên"}));
		comboBoxChucVu.setBounds(173, 112, 225, 25);
		contentPane.add(comboBoxChucVu);
		
		JLabel lbTitle = new JLabel("Đăng Ký");
		lbTitle.setForeground(new Color(220, 20, 60));
		lbTitle.setFont(new Font("Tahoma", Font.BOLD, 25));
		lbTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lbTitle.setBounds(353, 17, 129, 31);
		contentPane.add(lbTitle);
		
		JLabel lbUser = new JLabel("Username");
		lbUser.setHorizontalAlignment(SwingConstants.LEFT);
		lbUser.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lbUser.setBounds(21, 63, 97, 22);
		contentPane.add(lbUser);
		
		JLabel lbChucVu = new JLabel("Chức vụ");
		lbChucVu.setHorizontalAlignment(SwingConstants.LEFT);
		lbChucVu.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lbChucVu.setBounds(21, 113, 97, 22);
		contentPane.add(lbChucVu);
		
		JLabel lbPass = new JLabel("Password");
		lbPass.setHorizontalAlignment(SwingConstants.LEFT);
		lbPass.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lbPass.setBounds(21, 163, 97, 22);
		contentPane.add(lbPass);
		
		JLabel lbConfirmPass = new JLabel("Confirm Password");
		lbConfirmPass.setHorizontalAlignment(SwingConstants.LEFT);
		lbConfirmPass.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lbConfirmPass.setBounds(21, 213, 149, 22);
		contentPane.add(lbConfirmPass);
		
		tfUser = new JTextField();
		tfUser.setFont(new Font("Tahoma", Font.PLAIN, 17));
		tfUser.setBounds(173, 62, 225, 24);
		contentPane.add(tfUser);
		tfUser.setColumns(10);
		
		tfPass = new JPasswordField();
		tfPass.setFont(new Font("Tahoma", Font.PLAIN, 17));
		tfPass.setBounds(173, 162, 225, 24);
		contentPane.add(tfPass);
		
		tfConfirmPass = new JPasswordField();
		tfConfirmPass.setFont(new Font("Tahoma", Font.PLAIN, 17));
		tfConfirmPass.setBounds(173, 212, 225, 24);
		contentPane.add(tfConfirmPass);
		
		final JCheckBox chckbxNewCheckBox = new JCheckBox("Hiện mật khẩu ");
		chckbxNewCheckBox.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if(chckbxNewCheckBox.isSelected()) {
					tfPass.setEchoChar((char)0);
					tfConfirmPass.setEchoChar((char)0);
				} else {
					tfPass.setEchoChar('*');
					tfConfirmPass.setEchoChar('*');
				}
			}
		});
		chckbxNewCheckBox.setFont(new Font("Tahoma", Font.PLAIN, 16));
		chckbxNewCheckBox.setBounds(188, 243, 149, 21);
		contentPane.add(chckbxNewCheckBox);
		
		JButton btCreate = new JButton("Tạo tài khoản");
		btCreate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Bạn muốn tạo tài khoản ? ") == JOptionPane.YES_OPTION) {
					try {
						String tenDangNhap = tfUser.getText();
						String matKhau = tfPass.getText();
						String chucVu = comboBoxChucVu.getSelectedItem().toString() ;
						String ques = txtQues.getText();
						String ans = txtAns.getText();
						
						XuLi connec = new XuLi();
						connec.newAccount(tenDangNhap, matKhau, chucVu, ques, ans);
						JOptionPane.showMessageDialog(null, "Đã thêm thành công");
						clear();
						
					} catch (Exception e2) {
						JOptionPane.showMessageDialog(null, "Đã tồn tại tài khoản này");
					}
				}
			}
		});
		btCreate.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btCreate.setBounds(227, 290, 171, 31);
		contentPane.add(btCreate);
		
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
		btCancel.setBounds(478, 290, 103, 31);
		contentPane.add(btCancel);
		
		JLabel lbQues = new JLabel("Câu hỏi bảo mật");
		lbQues.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lbQues.setBounds(452, 86, 171, 25);
		contentPane.add(lbQues);
		
		txtQues = new JTextField();
		txtQues.setFont(new Font("Tahoma", Font.PLAIN, 17));
		txtQues.setColumns(10);
		txtQues.setBounds(478, 112, 318, 25);
		contentPane.add(txtQues);
		
		txtAns = new JTextField();
		txtAns.setFont(new Font("Tahoma", Font.PLAIN, 17));
		txtAns.setColumns(10);
		txtAns.setBounds(478, 188, 318, 25);
		contentPane.add(txtAns);
		
		JLabel lbAns = new JLabel("Trả lời");
		lbAns.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lbAns.setBounds(452, 162, 171, 25);
		contentPane.add(lbAns);
	}
	
	void clear() {
		tfUser.setText("");
		tfPass.setText("");
		tfConfirmPass.setText("");
		comboBoxChucVu.setSelectedItem("Quản lí");
		txtQues.setText("");
		txtAns.setText("");
	}
}
	
