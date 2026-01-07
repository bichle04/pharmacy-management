package qliHieuThuoc;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.DefaultComboBoxModel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.Vector;

import com.toedter.calendar.JDateChooser;


public class MainAdminql extends JFrame {
	
	private JPanel contentPane;
	private JTextField txtmathuoc;
	private JTextField txttenthuoc;
	private JTextField txtncc;
	private JTextField txtqc;
	private JTextField txtdg;
	private JTable tablethuoc;
	private JTextField txtmnv;
	private JTextField txttnv;
	private JTextField txtcccd;
	private JTextField txtdc;
	private JTextField txtsdt;
	private JTable tablenhanvien;
	private JTextField txtMaKH;
	private JTextField txtTenKH;
	private JTextField txtSDT;
	private JTable tablekhachhang;
	private JTextField tfMaHD;
	private JTextField tfMaNV;
	private JTextField tfMaKH;
	private JTextField tfTongTien;
	private JTextField tfTongTienHD;
	private JTable tablehd;
	private JTable tablecthd;
	private JTextField tfMaThuoc;
	private JTextField tfSL;
	private JTextField tfDonGia;
	public  JComboBox cbbTenThuoc;
	private JTextField txtTongTienDaBan;
	private JTextField txtTongSLThuoc;
	private JTextField txtTongSoHD;
	private JTable table;
	
	XuLi connec = new XuLi();

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainAdminql frame = new MainAdminql();
					frame.setVisible(true);
					frame.setLocationRelativeTo(null);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public MainAdminql() {
		setTitle("Quản lí");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1200, 650);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(10, 21, 1166, 540);
		contentPane.add(tabbedPane);
		
//----------------------------------------------THUỐC----------------------------------------------
		JPanel thuoc = new JPanel();
		tabbedPane.addTab("Thuốc", null, thuoc, null);
		thuoc.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 1147, 188);
		thuoc.add(panel);
		panel.setLayout(null);
		
		JLabel lbmathuoc = new JLabel("Mã Thuốc:");
		lbmathuoc.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbmathuoc.setForeground(new Color(128, 0, 64));
		lbmathuoc.setBounds(10, 22, 72, 25);
		panel.add(lbmathuoc);
		
		JLabel lbtenthuoc = new JLabel("Tên Thuốc:");
		lbtenthuoc.setForeground(new Color(128, 0, 64));
		lbtenthuoc.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbtenthuoc.setBounds(10, 52, 90, 25);
		panel.add(lbtenthuoc);
		
		JLabel lbncc = new JLabel("Nhà Cung Cấp:");
		lbncc.setForeground(new Color(128, 0, 64));
		lbncc.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbncc.setBounds(10, 82, 105, 25);
		panel.add(lbncc);
		
		JLabel lbnsx = new JLabel("Ngày Sản Xuất:");
		lbnsx.setForeground(new Color(128, 0, 64));
		lbnsx.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbnsx.setBounds(10, 112, 105, 25);
		panel.add(lbnsx);
		
		JLabel lbhsd = new JLabel("Hạn Sử Dụng:");
		lbhsd.setForeground(new Color(128, 0, 64));
		lbhsd.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbhsd.setBounds(10, 142, 105, 25);
		panel.add(lbhsd);
		
		txtmathuoc = new JTextField();
		txtmathuoc.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtmathuoc.setBounds(112, 20, 125, 25);
		panel.add(txtmathuoc);
		txtmathuoc.setColumns(10);		
		
		txttenthuoc = new JTextField();
		txttenthuoc.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txttenthuoc.setBounds(112, 50, 125, 25);
		panel.add(txttenthuoc);
		txttenthuoc.setColumns(10);
		
		txtncc = new JTextField();
		txtncc.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtncc.setBounds(112, 80, 125, 25);
		panel.add(txtncc);
		txtncc.setColumns(10);
		
		JSeparator separator = new JSeparator();
		separator.setForeground(new Color(0, 128, 255));
		separator.setBounds(0, 176, 1164, 2);
		panel.add(separator);
		
		JLabel lbdvn = new JLabel("Đơn Vị Tính:");
		lbdvn.setForeground(new Color(128, 0, 64));
		lbdvn.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbdvn.setBounds(546, 82, 85, 25);
		panel.add(lbdvn);

		JLabel lbnhomthuoc = new JLabel("Nhóm Thuốc:");
		lbnhomthuoc.setForeground(new Color(128, 0, 64));
		lbnhomthuoc.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbnhomthuoc.setBounds(546, 22, 90, 25);
		panel.add(lbnhomthuoc);
		
		String n[]= {"Tuýp","Ống","Vỉ","Gói"};
		final JComboBox comboBoxdvt = new JComboBox(n);
		comboBoxdvt.setFont(new Font("Tahoma", Font.PLAIN, 13));
		comboBoxdvt.setBounds(675, 80, 105, 25);
		panel.add(comboBoxdvt);
		
		JLabel lbphanloai = new JLabel("Phân Loại:");
		lbphanloai.setForeground(new Color(128, 0, 64));
		lbphanloai.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbphanloai.setBounds(258, 22, 105, 25);
		panel.add(lbphanloai);
		
		JLabel lbqc = new JLabel("Quy Cách Đóng Gói:");
		lbqc.setForeground(new Color(128, 0, 64));
		lbqc.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbqc.setBounds(258, 82, 128, 25);
		panel.add(lbqc);
		
		JLabel lbdg = new JLabel("Đơn Giá:");
		lbdg.setForeground(new Color(128, 0, 64));
		lbdg.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbdg.setBounds(258, 142, 105, 25);
		panel.add(lbdg);
		
		JLabel lbtt = new JLabel("Trạng Thái:");
		lbtt.setForeground(new Color(128, 0, 64));
		lbtt.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbtt.setBounds(546, 142, 90, 25);
		panel.add(lbtt);
		
		String z[]= {"Thuốc điều trị bệnh da liễu","Thuốc chống dị ứng","Thực phẩm chức năng","Thuốc chữa đau dạ dày","Thuốc hạ sốt"};
		final JComboBox comboBoxnhomthuoc = new JComboBox(z);
		comboBoxnhomthuoc.setFont(new Font("Tahoma", Font.PLAIN, 13));
		comboBoxnhomthuoc.setBounds(640, 20, 180, 25);
		panel.add(comboBoxnhomthuoc);
		
		String h[]= {"Thuốc Kê đơn","Thuốc không kê đơn"};
		final JComboBox comboBoxpl = new JComboBox(h);
		comboBoxpl.setFont(new Font("Tahoma", Font.PLAIN, 13));
		comboBoxpl.setBounds(389, 20, 137, 25);
		panel.add(comboBoxpl);
		
		txtqc = new JTextField();
		txtqc.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtqc.setBounds(389, 80, 137, 25);
		panel.add(txtqc);
		txtqc.setColumns(10);
		
		String k[]= {"Còn","Hết"};
		final JComboBox comboBoxtt = new JComboBox(k);
		comboBoxtt.setFont(new Font("Tahoma", Font.PLAIN, 13));
		comboBoxtt.setBounds(675, 140, 105, 25);
		panel.add(comboBoxtt);		

		txtdg = new JTextField();
		txtdg.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtdg.setBounds(389, 140, 137, 25);
		panel.add(txtdg);
		txtdg.setColumns(10);		
		
		final JDateChooser datensx = new JDateChooser();
		datensx.setBounds(112, 110, 125, 25);
		panel.add(datensx);
		
		final  JDateChooser datehsd = new JDateChooser();
		datehsd.setBounds(112, 140, 125, 25);
		panel.add(datehsd);		
		
		tablethuoc = new JTable();
		tablethuoc.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int row=tablethuoc.getSelectedRow();
				if(row>=0) {
					txtmathuoc.setText(tablethuoc.getValueAt(row,0).toString());
					txttenthuoc.setText(tablethuoc.getValueAt(row,1).toString());
					comboBoxpl.setSelectedItem(tablethuoc.getValueAt(row,2).toString());
					comboBoxnhomthuoc.setSelectedItem(tablethuoc.getValueAt(row,3).toString());
					txtqc.setText(tablethuoc.getValueAt(row,4).toString());
					try {
						java.util.Date nsxt = new SimpleDateFormat("dd-MM-yyyy").parse((String)tablethuoc.getValueAt(row,5));
						datensx.setDate(nsxt);
						java.util.Date hsdt = new SimpleDateFormat("dd-MM-yyyy").parse((String)tablethuoc.getValueAt(row,6));
						datehsd.setDate(hsdt);
					} catch (ParseException ex) {
						ex.printStackTrace();
					}
					comboBoxdvt.setSelectedItem(tablethuoc.getValueAt(row,7).toString());
					txtdg.setText(tablethuoc.getValueAt(row,8).toString());
					comboBoxtt.setSelectedItem(tablethuoc.getValueAt(row,9).toString());
					txtncc.setText(tablethuoc.getValueAt(row,10).toString());
				
				}
			}
		});
		tablethuoc.setModel(new DefaultTableModel(
				new Object[][] {
				},
				new String[] {
					"Mã thuốc", "Tên thuốc", "Phân loại", "Nhóm thuốc", "Quy cách đóng gói", "Ngày sản xuất", "Hạn sử dụng", "Đơn vị tính", "Đơn giá", "Trạng thái", "Nhà cung cấp"
				}
			));
			tablethuoc.getColumnModel().getColumn(0).setPreferredWidth(40);
			tablethuoc.getColumnModel().getColumn(1).setPreferredWidth(120);
			tablethuoc.getColumnModel().getColumn(2).setPreferredWidth(100);
			tablethuoc.getColumnModel().getColumn(3).setPreferredWidth(140);
			tablethuoc.getColumnModel().getColumn(4).setPreferredWidth(110);
			tablethuoc.getColumnModel().getColumn(5).setPreferredWidth(84);
			tablethuoc.getColumnModel().getColumn(6).setPreferredWidth(84);
			tablethuoc.getColumnModel().getColumn(7).setPreferredWidth(60);
			tablethuoc.getColumnModel().getColumn(8).setPreferredWidth(70);
			tablethuoc.getColumnModel().getColumn(9).setPreferredWidth(60);
			tablethuoc.getColumnModel().getColumn(10).setPreferredWidth(112);
		
// Thêm thuốc		
		JButton btthem = new JButton("Thêm");
		btthem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn thêm ? ") == JOptionPane.YES_OPTION) {
					try {
						int  mathuoc = Integer.parseInt(txtmathuoc.getText());
						String tenthuoc = txttenthuoc.getText();
						String ploai = comboBoxpl.getSelectedItem().toString() ;
						String nhomthuoc = comboBoxnhomthuoc.getSelectedItem().toString() ;
						String qcdonggoi = txtqc.getText();
						SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
						String nsx = sdf.format(datensx.getDate());
						String hsd = sdf.format(datehsd.getDate());
						String dvtinh = comboBoxdvt.getSelectedItem().toString() ;
						float dongia = Float.parseFloat(txtdg.getText());
						String trangthai = comboBoxtt.getSelectedItem().toString() ;
						String ncc = txtncc.getText();
						
						connec.themthuoc(mathuoc, tenthuoc, ploai, nhomthuoc, qcdonggoi, nsx, hsd, dvtinh, dongia, trangthai, ncc);
						loadInformationthuoc();
						
						JOptionPane.showMessageDialog(null, "Đã thêm thành công");
						txtmathuoc.setText("");
						txttenthuoc.setText("");
						comboBoxpl.setSelectedItem("Thuốc Kê đơn");
						comboBoxnhomthuoc.setSelectedItem("Thuốc điều trị bệnh da liễu");
						txtqc.setText("");
						datensx.setCalendar(null);
						datehsd.setCalendar(null);
						comboBoxdvt.setSelectedItem("Tuýp");
						txtdg.setText("");
						comboBoxtt.setSelectedItem("Còn");
						txtncc.setText("");
					} catch (Exception e2) {
						JOptionPane.showMessageDialog(null, "Không thêm được");
					}
					
				}
			}
		});
		btthem.setBackground(new Color(128, 255, 255));
		btthem.setFont(new Font("Tahoma", Font.BOLD, 15));
		btthem.setForeground(new Color(64, 0, 64));
		btthem.setBounds(835, 10, 100, 31);
		panel.add(btthem);
		
// Xoá thuốc
		JButton BTXOA = new JButton("Xoá");
		BTXOA.setForeground(new Color(64, 0, 64));
		BTXOA.setBackground(new Color(128, 255, 255));
		BTXOA.setFont(new Font("Tahoma", Font.BOLD, 15));
		BTXOA.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Xác nhận xoá ?") == JOptionPane.YES_OPTION) {
					try {
						int mathuoc = Integer.parseInt(txtmathuoc.getText());
						connec.xoathuoc(mathuoc);
						loadInformationthuoc();
						
						JOptionPane.showMessageDialog(null, "Đã xoá thành công");
						txtmathuoc.setText("");
						txttenthuoc.setText("");
						comboBoxpl.setSelectedItem("Thuốc Kê đơn");
						comboBoxnhomthuoc.setSelectedItem("Thuốc điều trị bệnh da liễu");
						txtqc.setText("");
						datensx.setCalendar(null);
						datehsd.setCalendar(null);
						comboBoxdvt.setSelectedItem("Tuýp");
						txtdg.setText("");
						comboBoxtt.setSelectedItem("Còn");
						txtncc.setText("");
					} catch (Exception e2) {
						JOptionPane.showMessageDialog(null, "Không xoá được");
					}
				}
			}		
		});
		BTXOA.setBounds(835, 48, 100, 31);
		panel.add(BTXOA);
		
// Sửa thông tin thuốc		
		JButton btnNewButton_2 = new JButton("Sửa");
		btnNewButton_2.setBackground(new Color(128, 255, 255));
		btnNewButton_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnNewButton_2.setForeground(new Color(64, 0, 64));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Xác nhận sửa ?") == JOptionPane.YES_OPTION) {
					try {
						int mthuoc = Integer.parseInt(txtmathuoc.getText());
						String tenthuoc = txttenthuoc.getText();
						String ploai = comboBoxpl.getSelectedItem().toString() ;
						String nhomthhuoc = comboBoxnhomthuoc.getSelectedItem().toString() ;
						SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
						String nsx = sdf.format(datensx.getDate());
						String hsd = sdf.format(datehsd.getDate());
						String qcdonggoi = txtqc.getText();
						String dvtinh = comboBoxdvt.getSelectedItem().toString() ;
						float dongia = Float.parseFloat(txtdg.getText());
						String trangthai = comboBoxtt.getSelectedItem().toString() ;
						String ncc = txtncc.getText();
							
						connec.suathuoc(mthuoc, tenthuoc, ploai, nhomthhuoc, qcdonggoi, nsx, hsd, dvtinh, dongia, trangthai, ncc);		
						loadInformationthuoc();
						
						JOptionPane.showMessageDialog(null, "Đã sửa thành công");
						txtmathuoc.setText("");
						txttenthuoc.setText("");
						comboBoxpl.setSelectedItem("Thuốc Kê đơn");
						comboBoxnhomthuoc.setSelectedItem("Thuốc điều trị bệnh da liễu");
						txtqc.setText("");
						datensx.setCalendar(null);
						datehsd.setCalendar(null);
						comboBoxdvt.setSelectedItem("Tuýp");
						txtdg.setText("");
						comboBoxtt.setSelectedItem("Còn");
						txtncc.setText("");
					} catch (Exception e2) {
						JOptionPane.showMessageDialog(null, "Không sửa được");
					}	
				}	
			}
		});
		btnNewButton_2.setBounds(835, 90, 100, 31);
		panel.add(btnNewButton_2);
		
		
// Hiển thị
		loadInformationthuoc();
		
// Tìm kiếm 
		JButton bttimkiem = new JButton("Tìm");
		bttimkiem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int mathuoc = Integer.parseInt(txtmathuoc.getText());
					ResultSet rs1 = connec.timtheoma(mathuoc);
					DefaultTableModel dtm = (DefaultTableModel) tablethuoc.getModel();
					dtm.setRowCount(0);	
						try {
							while(rs1.next()) {
								Vector<Object> vec = new Vector<Object>();
								vec.add(rs1.getInt("mathuoc"));
								vec.add(rs1.getString("tenthuoc"));
								vec.add(rs1.getString("ploai"));
								vec.add(rs1.getString("nhomthuoc"));
								vec.add(rs1.getString("qcdonggoi"));
								vec.add(rs1.getString("nsx"));
								vec.add(rs1.getString("hsd"));
								vec.add(rs1.getString("dvtinh"));
								vec.add(rs1.getFloat("dongia"));
								vec.add(rs1.getString("trangthai"));
								vec.add(rs1.getString("ncc"));
								dtm.addRow(vec);
							}
						} catch (SQLException e1) {
							e1.printStackTrace();
						}
				} catch (Exception e2) {
					JOptionPane.showMessageDialog(null, "Không tìm thấy thuốc này");
				}
			}
		});
		bttimkiem.setBackground(new Color(128, 255, 255));
		bttimkiem.setFont(new Font("Tahoma", Font.BOLD, 15));
		bttimkiem.setForeground(new Color(64, 0, 64));
		bttimkiem.setBounds(835, 131, 100, 33);
		panel.add(bttimkiem);
		
		JLabel lbanh1 = new JLabel("New label");
		lbanh1.setBounds(947, 0, 200, 178);
		panel.add(lbanh1);
		lbanh1.setIcon(new ImageIcon(new ImageIcon(MainAdminql.class.getResource("assets/medical-gdc3738cf8_1280.png")).getImage().getScaledInstance(202, 178, Image.SCALE_SMOOTH)));
		
		
		JScrollPane scrollPane = new JScrollPane(tablethuoc);
		scrollPane.setBounds(13, 201, 1134, 280);
		thuoc.add(scrollPane);
				
		JButton btqvThuoc = new JButton("Quay về");
		btqvThuoc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				loadInformationthuoc();
				
				txtmathuoc.setText("");
				txttenthuoc.setText("");
				comboBoxpl.setSelectedItem("Thuốc Kê đơn");
				comboBoxnhomthuoc.setSelectedItem("Thuốc điều trị bệnh da liễu");
				txtqc.setText("");
				datensx.setCalendar(null);
				datehsd.setCalendar(null);
				comboBoxdvt.setSelectedItem("Tuýp");
				txtdg.setText("");
				comboBoxtt.setSelectedItem("Còn");
				txtncc.setText("");
			}
		});
		btqvThuoc.setFont(new Font("Times New Roman", Font.ITALIC, 17));
		btqvThuoc.setBounds(1052, 484, 95, 25);
		thuoc.add(btqvThuoc);
				
//----------------------------------------------NHÂN VIÊN----------------------------------------------
		JPanel nhanvien = new JPanel();
		nhanvien.setForeground(new Color(128, 255, 255));
		tabbedPane.addTab("Nhân Viên", null, nhanvien, null);
		nhanvien.setLayout(null);
				
		JSeparator separator_1 = new JSeparator();
		separator_1.setBounds(0, 221, 1161, 2);
		nhanvien.add(separator_1);
				
		JLabel lbmnv = new JLabel("Mã Nhân Viên:");
		lbmnv.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbmnv.setForeground(new Color(128, 0, 0));
		lbmnv.setBounds(70, 47, 100, 25);
		nhanvien.add(lbmnv);
				
		JLabel lbtennv = new JLabel("Tên Nhân Viên:");
		lbtennv.setForeground(new Color(128, 0, 0));
		lbtennv.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbtennv.setBounds(70, 82, 100, 25);
		nhanvien.add(lbtennv);
				
		JLabel lbngsinh = new JLabel("Ngày/Tháng/Năm Sinh:");
		lbngsinh.setForeground(new Color(128, 0, 0));
		lbngsinh.setFont(new Font("Tahoma", Font.BOLD, 12));
		lbngsinh.setBounds(70, 117, 150, 25);
		nhanvien.add(lbngsinh);
				
		JLabel lbcmnd = new JLabel("CMND/CCCD:");
		lbcmnd.setForeground(new Color(128, 0, 0));
		lbcmnd.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbcmnd.setBounds(470, 47, 100, 25);
		nhanvien.add(lbcmnd);
				
		JLabel lbdchi = new JLabel("Địa Chỉ:");
		lbdchi.setForeground(new Color(128, 0, 0));
		lbdchi.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbdchi.setBounds(470, 82, 91, 25);
		nhanvien.add(lbdchi);
				
		JLabel lbsdt = new JLabel("Số Điện Thoại:");
		lbsdt.setForeground(new Color(128, 0, 0));
		lbsdt.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbsdt.setBounds(470, 117, 100, 25);
		nhanvien.add(lbsdt);
				
		JLabel lbgt = new JLabel("Giới Tính:");
		lbgt.setForeground(new Color(128, 0, 0));
		lbgt.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbgt.setBounds(70, 152, 73, 25);
		nhanvien.add(lbgt);
				
		txtmnv = new JTextField();
		txtmnv.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtmnv.setHorizontalAlignment(SwingConstants.RIGHT);
		txtmnv.setBounds(220, 45, 196, 25);
		nhanvien.add(txtmnv);
		txtmnv.setColumns(10);
				
		txttnv = new JTextField();
		txttnv.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txttnv.setHorizontalAlignment(SwingConstants.LEFT);
		txttnv.setColumns(10);
		txttnv.setBounds(220, 80, 196, 25);
		nhanvien.add(txttnv);
		
		final JDateChooser dateNV = new JDateChooser();
		dateNV.setBounds(220, 115, 196, 25);
		nhanvien.add(dateNV);
				
		txtcccd = new JTextField();
		txtcccd.setHorizontalAlignment(SwingConstants.LEFT);
		txtcccd.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtcccd.setColumns(10);
		txtcccd.setBounds(570, 45, 196, 25);
		nhanvien.add(txtcccd);
				
		txtdc = new JTextField();
		txtdc.setHorizontalAlignment(SwingConstants.LEFT);
		txtdc.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtdc.setColumns(10);
		txtdc.setBounds(570, 80, 196, 25);
		nhanvien.add(txtdc);
				
		txtsdt = new JTextField();
		txtsdt.setHorizontalAlignment(SwingConstants.LEFT);
		txtsdt.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtsdt.setColumns(10);
		txtsdt.setBounds(570, 115, 196, 25);
		nhanvien.add(txtsdt);
		
		String l[]= {"Nam","Nữ"};
		final JComboBox cbgt = new JComboBox(l);
		cbgt.setFont(new Font("Tahoma", Font.PLAIN, 13));
		cbgt.setBounds(265, 150, 103, 25);
		nhanvien.add(cbgt);
			
		tablenhanvien = new JTable();
		tablenhanvien.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int row=tablenhanvien.getSelectedRow();
				if(row>=0) {
					txtmnv.setText(tablenhanvien.getValueAt(row,0).toString());
					txttnv.setText(tablenhanvien.getValueAt(row,1).toString());
					try {
						java.util.Date d = new SimpleDateFormat("dd-MM-yyyy").parse((String)tablenhanvien.getValueAt(row,2));
						dateNV.setDate(d);
					} catch (ParseException e1) {
						e1.printStackTrace();
					}
					cbgt.setSelectedItem(tablenhanvien.getValueAt(row,3).toString());
					txtcccd.setText(tablenhanvien.getValueAt(row,4).toString());
					txtdc.setText(tablenhanvien.getValueAt(row,5).toString());
					txtsdt.setText(tablenhanvien.getValueAt(row,6).toString());
				}
			}
		});
		tablenhanvien.setModel(new DefaultTableModel(
			new Object[][] {{null, null, null, null, null, null, null}},
			new String[] {
				"Mã Nhân viên", "Tên Nhân Viên", "Ngày sinh", "Giới Tính", "CMND/CCCD", "Địa Chỉ", "SĐT"
			}
		));	
		
// Hiển thị nhân viên		
		loadInformationnv();
		JScrollPane scrollPane_1 = new JScrollPane(tablenhanvien);
		scrollPane_1.setBounds(31, 241, 1095, 235);
		nhanvien.add(scrollPane_1);
		
// Xoá nhân viên				
		JButton btxnv = new JButton("Xoá");
		btxnv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Xác nhận xoá ?") == JOptionPane.YES_OPTION) {
					try {
						String manv = txtmnv.getText();
						connec.xoanv(manv);
						loadInformationnv() ;
						
						JOptionPane.showMessageDialog(null, "Đã xoá thành công");
						txtmnv.setText("");
						txttnv.setText("");
						dateNV.setCalendar(null);
						cbgt.setSelectedItem("Nam");
						txtcccd.setText("");
						txtdc.setText("");
						txtsdt.setText("");
					} catch (Exception e2) {
						JOptionPane.showMessageDialog(null, "Không xoá được");
					}
				}
			}
		});
		btxnv.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btxnv.setBounds(980, 60, 110, 40);
		nhanvien.add(btxnv);
		
// Thêm nhân viên				
		JButton btthemnv = new JButton("Thêm");
		btthemnv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn thêm ? ") == JOptionPane.YES_OPTION) {
					try {
						String manv = txtmnv.getText();
						String hoten = txttnv.getText();
						SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
						String ngaysinh = sdf.format(dateNV.getDate());
						String gioitinh = cbgt.getSelectedItem().toString() ;
						String cccd = txtcccd.getText();
						String diachi = txtdc.getText();
						int sdt = Integer.parseInt(txtsdt.getText());
						
						connec.themnv(manv, hoten, ngaysinh, gioitinh, cccd, diachi, sdt);
						loadInformationnv() ;
						
						JOptionPane.showMessageDialog(null, "Đã thêm thành công");
						txtmnv.setText("");
						txttnv.setText("");
						dateNV.setCalendar(null);
						cbgt.setSelectedItem("Nam");
						txtcccd.setText("");
						txtdc.setText("");
						txtsdt.setText("");
					}catch (Exception e1) {
						JOptionPane.showMessageDialog(null, "Không thêm được");
					}
				}
			}
		});
		btthemnv.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btthemnv.setBounds(830, 60, 110, 40);
		nhanvien.add(btthemnv);
		
// Tìm nhân viên				
		JButton bttnv = new JButton("Tìm kiếm");
		bttnv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String manv = txtmnv.getText();					
					ResultSet rs1 = connec.timnv(manv);
					DefaultTableModel dtm = (DefaultTableModel)tablenhanvien .getModel();
					dtm.setRowCount(0);	
					try {
						while(rs1.next()) {
							Vector<Object> vec = new Vector<Object>();
							vec.add(rs1.getInt("manv"));
							vec.add(rs1.getString("hoten"));
							vec.add(rs1.getString("ngaysinh"));
							vec.add(rs1.getString("gioitinh"));
							vec.add(rs1.getString("cccd"));
							vec.add(rs1.getString("diachi"));
							vec.add(rs1.getString("sdt"));					
							dtm.addRow(vec);
						}
					} catch (SQLException e1) {
						e1.printStackTrace();
					}
				} catch (Exception e2) {
					JOptionPane.showMessageDialog(null, "Không tìm thấy nhân viên");
				}
			}
		});
		bttnv.setFont(new Font("Tahoma", Font.PLAIN, 17));
		bttnv.setBounds(980, 130, 110, 40);
		nhanvien.add(bttnv);
		
// Sửa nhân viên				
		JButton btsnv = new JButton("Sửa");
		btsnv.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Xác nhận sửa ?") == JOptionPane.YES_OPTION) {
					try {
						String manv=txtmnv.getText();
						String hoten=txttnv.getText();
						SimpleDateFormat sdf= new SimpleDateFormat("dd-MM-yyyy");
						String ngaysinh=sdf.format(dateNV.getDate());
						String gioitinh=cbgt.getSelectedItem().toString() ;
						String cccd=txtcccd .getText();
						String diachi=txtdc.getText();
						int sdt = Integer.parseInt(txtsdt.getText());						
						
						connec.suanv(manv, hoten, ngaysinh, gioitinh, cccd, diachi, sdt);
						loadInformationnv() ;
						
						JOptionPane.showMessageDialog(null, "Đã sửa thành công");
						txtmnv.setText("");
						txttnv.setText("");
						dateNV.setCalendar(null);
						cbgt.setSelectedItem("Nam");
						txtcccd.setText("");
						txtdc.setText("");
						txtsdt.setText("");
					} catch (Exception e2) {
						JOptionPane.showMessageDialog(null, "Không sửa được");
					}
				}
			}
		});
		btsnv.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btsnv.setBounds(830, 130, 110, 40);
		nhanvien.add(btsnv);

		
		JButton btqvNV = new JButton("Quay về");
		btqvNV.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				loadInformationnv();
				
				txtmnv.setText("");
				txttnv.setText("");
				dateNV.setCalendar(null);
				cbgt.setSelectedItem("Nam");
				txtcccd.setText("");
				txtdc.setText("");
				txtsdt.setText("");
			}
		});
		btqvNV.setFont(new Font("Times New Roman", Font.ITALIC, 17));
		btqvNV.setBounds(1052, 482, 95, 25);
		nhanvien.add(btqvNV);		
				
//----------------------------------------------KHÁCH HÀNG----------------------------------------------		
		JPanel khachhang = new JPanel();
		tabbedPane.addTab("Khách Hàng", null, khachhang, null);
		khachhang.setLayout(null);
				
		JLabel lbmkh = new JLabel("Mã Khách Hàng :");
		lbmkh.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbmkh.setForeground(new Color(255, 0, 128));
		lbmkh.setBounds(70, 47, 109, 25);
		khachhang.add(lbmkh);
				
		JLabel lbtenkh = new JLabel("Tên Khách Hàng :");
		lbtenkh.setForeground(new Color(255, 0, 128));
		lbtenkh.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbtenkh.setBounds(70, 82, 116, 25);
		khachhang.add(lbtenkh);
				
		JLabel lbgtkh = new JLabel("Giới Tính :");
		lbgtkh.setForeground(new Color(255, 0, 128));
		lbgtkh.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbgtkh.setBounds(70, 117, 90, 25);
		khachhang.add(lbgtkh);
				
		JLabel lbNS = new JLabel("Ngày Sinh :");
		lbNS.setForeground(new Color(255, 0, 128));
		lbNS.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbNS.setBounds(450, 47, 90, 25);
		khachhang.add(lbNS);
				
		JLabel lbsdtkh = new JLabel("Số Điện Thoại :");
		lbsdtkh.setForeground(new Color(255, 0, 128));
		lbsdtkh.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbsdtkh.setBounds(450, 82, 115, 25);
		khachhang.add(lbsdtkh);
			
		txtMaKH = new JTextField();
		txtMaKH.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtMaKH.setBounds(190, 45, 155, 25);
		khachhang.add(txtMaKH);
		txtMaKH.setColumns(10);
				
		txtTenKH = new JTextField();  
		txtTenKH.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtTenKH.setColumns(10);
		txtTenKH.setBounds(190, 80, 155, 25);
		khachhang.add(txtTenKH);
				
		txtSDT = new JTextField();
		txtSDT.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtSDT.setColumns(10);
		txtSDT.setBounds(560, 80, 155, 25);
		khachhang.add(txtSDT);
		
		final JDateChooser date = new JDateChooser();
		date.setBounds(560, 45, 155, 25);
		khachhang.add(date);
		
		final JComboBox cbbGT = new JComboBox();
		cbbGT.setFont(new Font("Tahoma", Font.PLAIN, 13));
		cbbGT.setModel(new DefaultComboBoxModel(new String[] {"Nam","Nữ"}));
		cbbGT.setBounds(225, 115, 90, 25);
		khachhang.add(cbbGT);

// Thêm khách hàng			
		JButton btthemkh = new JButton("Thêm");
		btthemkh.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btthemkh.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Bạn có chắc chắn muốn thêm ? ") == JOptionPane.YES_OPTION) {
					try {
						int makh = Integer.parseInt(txtMaKH.getText());
						String hoten = txtTenKH.getText();
						SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
						String ngaysinh = sdf.format(date.getDate());
						String gioitinh = cbbGT.getSelectedItem().toString();
						String sdt = txtSDT.getText();
						
						connec.themKH(makh, hoten, ngaysinh, gioitinh, sdt);
						loadInformationKH() ;
						
						JOptionPane.showMessageDialog(null, "Đã thêm thành công");
						txtMaKH.setText("");
						txtTenKH.setText("");
						date.setCalendar(null);
						cbbGT.setSelectedItem("Nam");
						txtSDT.setText("");
					}catch (Exception e1) {
						JOptionPane.showMessageDialog(null, "Không thêm được");
					}	
				}
			}
		});
		btthemkh.setBackground(new Color(128, 128, 255));
		btthemkh.setBounds(800, 40, 110, 40);
		khachhang.add(btthemkh);
		
// Sửa thông tin khách hàng		
		JButton btsuakh = new JButton("Sửa");
		btsuakh.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btsuakh.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Xác nhận sửa ?") == JOptionPane.YES_OPTION) {
					try {
						int makh = Integer.parseInt(txtMaKH.getText());
						String hoten = txtTenKH.getText();
						SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
						String ngaysinh = sdf.format(date.getDate());
						String gioitinh = cbbGT.getSelectedItem().toString();
						String sdt = txtSDT.getText();
						
						connec.suaKH(makh, hoten, ngaysinh, gioitinh, sdt);					
						loadInformationKH();
						
						JOptionPane.showMessageDialog(null, "Đã sửa thành công");
						txtMaKH.setText("");
						txtTenKH.setText("");
						date.setCalendar(null);
						cbbGT.setSelectedItem("Nam");
						txtSDT.setText("");
					} catch (Exception e2) {
						JOptionPane.showMessageDialog(null, "Không sửa được");
					}	
				}	
			}
		});
		btsuakh.setBackground(new Color(128, 128, 255));
		btsuakh.setBounds(800, 110, 110, 40);
		khachhang.add(btsuakh);
		
// Xoá khách hàng		
		JButton btxkh = new JButton("Xóa");
		btxkh.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btxkh.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Xác nhận xoá ?") == JOptionPane.YES_OPTION) {
					try {
						int makh = Integer.parseInt(txtMaKH.getText());
						connec.xoaKH(makh);
						loadInformationKH() ;
						
						JOptionPane.showMessageDialog(null, "Đã xoá thành công");
						txtMaKH.setText("");
						txtTenKH.setText("");
						date.setCalendar(null);
						cbbGT.setSelectedItem("Nam");
						txtSDT.setText("");
					} catch (Exception e2) {
						JOptionPane.showMessageDialog(null, "Không xoá được");
					}
				}
			}
		});
		btxkh.setBackground(new Color(128, 128, 255));
		btxkh.setBounds(950, 40, 110, 40);
		khachhang.add(btxkh);
		
// Tìm khách hàng	
		JButton bttkh = new JButton("Tìm");
		bttkh.setFont(new Font("Tahoma", Font.PLAIN, 17));
		bttkh.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int makh = Integer.parseInt(txtMaKH.getText());
					ResultSet rs1 = connec.timKH(makh);
					DefaultTableModel dtm2 = (DefaultTableModel) tablekhachhang.getModel();
					dtm2.setRowCount(0);	
						try {
							while(rs1.next()) {
								Vector<Object> vec = new Vector<Object>();
								vec.add(rs1.getInt("makh"));
								vec.add(rs1.getString("hoten"));							
								vec.add(rs1.getString("ngaysinh"));
								vec.add(rs1.getString("gioitinh"));
								vec.add(rs1.getString("sdt"));
								dtm2.addRow(vec);
							}
						} catch (SQLException e1) {
							e1.printStackTrace();
						}
				} catch (Exception e2) {
					JOptionPane.showMessageDialog(null, "Không tìm thấy khách hàng");
				}
			}
		});
		bttkh.setBackground(new Color(128, 128, 255));
		bttkh.setBounds(950, 110, 110, 40);
		khachhang.add(bttkh);
				
		tablekhachhang = new JTable();
		tablekhachhang.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int row=tablekhachhang.getSelectedRow();
				if(row>=0) {
					txtMaKH .setText(tablekhachhang.getValueAt(row,0).toString());
					txtTenKH.setText(tablekhachhang.getValueAt(row,1).toString());
					try {
						java.util.Date d = new SimpleDateFormat("dd-MM-yyyy").parse((String)tablekhachhang.getValueAt(row,2));
						date.setDate(d);
					} catch (ParseException e1) {
						e1.printStackTrace();
					}
					cbbGT.setSelectedItem(tablekhachhang.getValueAt(row,3).toString());
					txtSDT.setText(tablekhachhang.getValueAt(row,4).toString());
				}
			}
		});
		tablekhachhang.setModel(new DefaultTableModel(
			new Object[][] {},
			new String[] { "Mã khách hàng", "Tên khách hàng", "Ngày sinh", "Giới tính", "SĐT" }
		));
		
// Hiển thị khách hàng		
		loadInformationKH();
		JScrollPane scrollPane_2 = new JScrollPane(tablekhachhang);
		scrollPane_2.setBounds(45, 183, 1072, 288);
		khachhang.add(scrollPane_2);
		
		JButton btqvKH = new JButton("Quay về");
		btqvKH.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				loadInformationKH();
				
				txtMaKH.setText("");
				txtTenKH.setText("");
				date.setCalendar(null);
				cbbGT.setSelectedItem("Nam");
				txtSDT.setText("");
			}
		});
		btqvKH.setFont(new Font("Times New Roman", Font.ITALIC, 17));
		btqvKH.setBounds(1052, 482, 95, 25);
		khachhang.add(btqvKH);
		
//----------------------------------------------HOÁ ĐƠN----------------------------------------------			
		JPanel hoadon = new JPanel();
		tabbedPane.addTab("Hóa Đơn", null, hoadon, null);
		hoadon.setLayout(null);
		
		JLabel lbmahd = new JLabel("Mã Hóa Đơn :");
		lbmahd.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbmahd.setForeground(new Color(0, 128, 64));
		lbmahd.setBounds(15, 22, 95, 25);
		hoadon.add(lbmahd);
		
		JLabel lbngaylap = new JLabel("Ngày Lập :");
		lbngaylap.setForeground(new Color(0, 128, 64));
		lbngaylap.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbngaylap.setBounds(15, 52, 83, 25);
		hoadon.add(lbngaylap);
		
		JLabel lbnv = new JLabel("Mã Nhân Viên :");
		lbnv.setForeground(new Color(0, 128, 64));
		lbnv.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbnv.setBounds(15, 82, 100, 25);
		hoadon.add(lbnv);
		
		JLabel lbkh = new JLabel("Mã Khách Hàng :");
		lbkh.setForeground(new Color(0, 128, 64));
		lbkh.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbkh.setBounds(270, 22, 110, 25);
		hoadon.add(lbkh);
		
		JLabel lbtong = new JLabel("Tổng Tiền :");
		lbtong.setForeground(new Color(0, 128, 64));
		lbtong.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbtong.setBounds(270, 112, 83, 25);
		hoadon.add(lbtong);
		
		tfMaHD = new JTextField();
		tfMaHD.setFont(new Font("Tahoma", Font.PLAIN, 13));
		tfMaHD.setBounds(120, 20, 120, 25);
		tfMaHD.setColumns(10);
		hoadon.add(tfMaHD);		
		
		tfMaNV = new JTextField();
		tfMaNV.setFont(new Font("Tahoma", Font.PLAIN, 13));
		tfMaNV.setEditable(false);
		tfMaNV.setColumns(10);
		tfMaNV.setBounds(120, 80, 120, 25);
		hoadon.add(tfMaNV);
		
		tfMaKH = new JTextField();
		tfMaKH.setFont(new Font("Tahoma", Font.PLAIN, 13));
		tfMaKH.setEditable(false);
		tfMaKH.setColumns(10);
		tfMaKH.setBounds(385, 20, 112, 25);
		hoadon.add(tfMaKH);
		
		tfTongTien = new JTextField();
		tfTongTien.setFont(new Font("Tahoma", Font.PLAIN, 13));
		tfTongTien.setEditable(false);
		tfTongTien.setColumns(10);
		tfTongTien.setBounds(385, 110, 112, 25);
		hoadon.add(tfTongTien);
		
		final JDateChooser dateChooserNLap = new JDateChooser();
		dateChooserNLap.setBounds(120, 50, 120, 25);
		hoadon.add(dateChooserNLap);
		
		JPanel panel_4 = new JPanel();
		panel_4.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "Chi Tiết Hoá Đơn", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(255, 128, 0)));
		panel_4.setBounds(504, 19, 647, 199);
		hoadon.add(panel_4);
		panel_4.setLayout(null);
		
// tạo comboBox tên thuốc
		cbbTenThuoc = new JComboBox();
		cbbTenThuoc.setFont(new Font("Tahoma", Font.PLAIN, 13));
		cbbTenThuoc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Connection connection;
				try {
					connection = DataHT.getConnection();						
					String sql = "select * from Thuoc where TenThuoc = ?";
					PreparedStatement pre = connection.prepareStatement(sql);
					pre.setString(1, (String)cbbTenThuoc.getSelectedItem());
					ResultSet rs = pre.executeQuery();
					
					while (rs.next())
					{
						tfMaThuoc.setText(rs.getString("MaThuoc"));
						tfDonGia.setText(rs.getString("DonGia"));
					}
					pre.close();
				} catch (Exception ex){
			        ex.printStackTrace(); 
				}			
			}
		});
		cbbTenThuoc.setBounds(120, 140, 120, 25);
		hoadon.add(cbbTenThuoc);		
		
		tablecthd = new JTable();
		tablecthd.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int row=tablecthd.getSelectedRow();
				if(row>=0) {
					tfMaThuoc.setText(tablecthd.getValueAt(row,0).toString());
					cbbTenThuoc.setSelectedItem(tablecthd.getValueAt(row,1).toString());
					tfSL.setText(tablecthd.getValueAt(row,2).toString());					
					tfDonGia.setText(tablecthd.getValueAt(row,3).toString());
					tfTongTien.setText(tablecthd.getValueAt(row,4).toString());
				}
			}
		});
		tablecthd.setModel(new DefaultTableModel(
			new Object[][] {{null, null, null, null, null},},
			new String[] { "Mã thuốc", "Tên thuốc", "Số lượng ", "Đơn giá", "Tổng tiền" }
		));
		tablecthd.getColumnModel().getColumn(0).setPreferredWidth(45);
		tablecthd.getColumnModel().getColumn(1).setPreferredWidth(170);
		tablecthd.getColumnModel().getColumn(2).setPreferredWidth(30);
		tablecthd.getColumnModel().getColumn(3).setPreferredWidth(70);
		tablecthd.getColumnModel().getColumn(4).setPreferredWidth(90);
		
		JScrollPane scrollPane_4 = new JScrollPane(tablecthd);
		scrollPane_4.setBounds(22, 20, 603, 137);
		panel_4.add(scrollPane_4);
		
		JSeparator separator_2 = new JSeparator();
		separator_2.setBounds(0, 241, 1151, 2);
		hoadon.add(separator_2);
		
		tablehd = new JTable();
		tablehd.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int row=tablehd.getSelectedRow();
				if(row>=0) {
					tfMaHD.setText(tablehd.getValueAt(row,0).toString());
					try {
						java.util.Date datenlap = new SimpleDateFormat("dd-MM-yyyy").parse((String)tablehd.getValueAt(row,1));
						dateChooserNLap.setDate(datenlap);
					} catch (ParseException e1) {
						e1.printStackTrace();
					}
					tfMaNV.setText(tablehd.getValueAt(row,2).toString());					
					tfMaKH.setText(tablehd.getValueAt(row,3).toString());
					tfTongTienHD.setText(tablehd.getValueAt(row,4).toString());
				}
			}
		});
		tablehd.setModel(new DefaultTableModel(
			new Object[][] {},
			new String[] { "Mã hoá đơn", "Ngày lập", "Mã nhân viên", "Tên khách hàng", "Tổng tiền" }
		));
		
// Hiển thị hoá đơn		
		loadInformationHD();
		tablehd.getColumnModel().getColumn(1).setPreferredWidth(105);
		tablehd.getColumnModel().getColumn(2).setPreferredWidth(98);
		
		JScrollPane scrollPane_3 = new JScrollPane(tablehd);
		scrollPane_3.setBounds(33, 253, 1087, 222);
		hoadon.add(scrollPane_3);
		
		tfTongTienHD = new JTextField();
		tfTongTienHD.setHorizontalAlignment(SwingConstants.RIGHT);
		tfTongTienHD.setFont(new Font("Tahoma", Font.PLAIN, 13));
		tfTongTienHD.setEditable(false);
		tfTongTienHD.setBounds(460, 163, 165, 25);
		panel_4.add(tfTongTienHD);
		tfTongTienHD.setColumns(10);
		
		JLabel lbmthd = new JLabel("Mã thuốc :");
		lbmthd.setForeground(new Color(0, 128, 64));
		lbmthd.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbmthd.setBounds(15, 112, 83, 25);
		hoadon.add(lbmthd);
		
		JLabel lbsol = new JLabel("Số Lượng :");
		lbsol.setForeground(new Color(0, 128, 64));
		lbsol.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbsol.setBounds(270, 82, 83, 25);
		hoadon.add(lbsol);
		
		JLabel lbdgia = new JLabel("Đơn Giá :");
		lbdgia.setForeground(new Color(0, 128, 64));
		lbdgia.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbdgia.setBounds(270, 52, 83, 25);
		hoadon.add(lbdgia);
		
		JLabel lbtthuoc = new JLabel("Tên Thuốc : ");
		lbtthuoc.setForeground(new Color(0, 128, 64));
		lbtthuoc.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbtthuoc.setBounds(15, 142, 83, 25);
		hoadon.add(lbtthuoc);
		
		tfMaThuoc = new JTextField();
		tfMaThuoc.setFont(new Font("Tahoma", Font.PLAIN, 13));
		tfMaThuoc.setEditable(false);
		tfMaThuoc.setColumns(10);
		tfMaThuoc.setBounds(120, 110, 120, 25);
		hoadon.add(tfMaThuoc);
		
		tfSL = new JTextField();
		tfSL.setFont(new Font("Tahoma", Font.PLAIN, 13));
		tfSL.setEditable(false);
		tfSL.setColumns(10);
		tfSL.setBounds(385, 80, 112, 25);
		hoadon.add(tfSL);
		
		tfDonGia = new JTextField();
		tfDonGia.setFont(new Font("Tahoma", Font.PLAIN, 13));
		tfDonGia.setEditable(false);
		tfDonGia.setColumns(10);
		tfDonGia.setBounds(385, 50, 112, 25);
		hoadon.add(tfDonGia);
		
		JLabel lbTongHD = new JLabel("TỔNG TIỀN HÓA ĐƠN");
		lbTongHD.setHorizontalAlignment(SwingConstants.CENTER);
		lbTongHD.setForeground(new Color(0, 128, 64));
		lbTongHD.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbTongHD.setBounds(310, 164, 140, 26);
		panel_4.add(lbTongHD);

// Tìm hoá đơn		
		JButton bttkhd = new JButton("Tìm");
		bttkhd.setFont(new Font("Tahoma", Font.PLAIN, 15));
		bttkhd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String mahd = tfMaHD.getText();
				ResultSet rs = connec.timHD(mahd);
				DefaultTableModel dtm1 = (DefaultTableModel)tablehd.getModel();
				dtm1.setRowCount(0);		
					try {
						while(rs.next()) {
							Vector<Object> vec = new Vector<Object>();
						    vec.add(rs.getString("mahd"));
						    vec.add(rs.getInt("makh"));	
						    vec.add(rs.getString("manv"));
						    vec.add(rs.getString("nglap"));								                   								                  								                
						    vec.add(rs.getFloat("tongtien"));
						    dtm1.addRow(vec);
						}
								
					} catch (SQLException e1) {
						e1.printStackTrace();
					}
				
				 loadInformationCTHD(mahd);	
			}
		});
		bttkhd.setBounds(140, 195, 100, 37);
		hoadon.add(bttkhd);

// Xoá hoá đơn
		JButton btxhd = new JButton("Xóa");
		btxhd.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btxhd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(JOptionPane.showConfirmDialog(null, "Xác nhận xoá hoá đơn ?") == JOptionPane.YES_OPTION) {
					try {
						String mahd = tfMaHD.getText();
						connec.xoaHD(mahd);
						connec.xoaCTHD(mahd);
						loadInformationCTHD(mahd);
						loadInformationHD();
						 		
						tfSL.setText("");
						tfTongTien.setText("0");
						dateChooserNLap.setCalendar(null);	
						tfMaNV.setText("");
						tfMaKH.setText("");
						tfTongTienHD.setText("0");
					} catch (Exception e2) {
						 e2.printStackTrace();
					}
				}
			}
		});
		btxhd.setBounds(276, 195, 100, 37);
		hoadon.add(btxhd);
		
		JButton btqvHD = new JButton("Quay về");
		btqvHD.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				loadInformationHD();
				loadInformationCTHD(null);
							
				tfSL.setText("");
				tfTongTien.setText("");
				dateChooserNLap.setCalendar(null);	
				tfMaNV.setText("");
				tfMaKH.setText("");
				tfTongTienHD.setText("");
			}
		});
		btqvHD.setFont(new Font("Times New Roman", Font.ITALIC, 17));
		btqvHD.setBounds(1052, 482, 95, 25);
		hoadon.add(btqvHD);	
		
		JButton btthoat = new JButton("THOÁT");
		btthoat.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				Login frame = new Login();
				frame.setVisible(true);
				frame.setLocationRelativeTo(null);
			}
		});
		btthoat.setBackground(new Color(128, 255, 0));
		btthoat.setFont(new Font("Tahoma", Font.BOLD, 13));
		btthoat.setBounds(20, 565, 95, 42);
		contentPane.add(btthoat);		
		combobox();
		
//-----------------------------------------------THỐNG KÊ-----------------------------------------------			
		JPanel thongke = new JPanel();
		tabbedPane.addTab("Thống kê ", null, thongke, null);
		thongke.setLayout(null);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(new TitledBorder(null, "Thống kê chi tiết", TitledBorder.LEADING, TitledBorder.TOP, null, new Color(255, 0, 0)));
		panel_1.setBounds(575, 29, 537, 196);
		thongke.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel tongthuoc = new JLabel("TỔNG TIỀN ĐÃ BÁN :");
		tongthuoc.setFont(new Font("Tahoma", Font.BOLD, 13));
		tongthuoc.setBounds(50, 40, 170, 25);
		panel_1.add(tongthuoc);
		
		JLabel TONGTHUOC = new JLabel("TỔNG SỐ LƯỢNG THUỐC ĐÃ BÁN :");
		TONGTHUOC.setFont(new Font("Tahoma", Font.BOLD, 13));
		TONGTHUOC.setBounds(50, 90, 233, 25);
		panel_1.add(TONGTHUOC);
		
		JLabel TONGHD = new JLabel("TỔNG SỐ HÓA ĐƠN :");
		TONGHD.setFont(new Font("Tahoma", Font.BOLD, 13));
		TONGHD.setBounds(50, 140, 136, 25);
		panel_1.add(TONGHD);
		
		txtTongTienDaBan = new JTextField();
		txtTongTienDaBan.setHorizontalAlignment(SwingConstants.RIGHT);
		txtTongTienDaBan.setBounds(267, 37, 228, 25);
		panel_1.add(txtTongTienDaBan);
		txtTongTienDaBan.setColumns(10);
		
		txtTongSLThuoc = new JTextField();
		txtTongSLThuoc.setHorizontalAlignment(SwingConstants.RIGHT);
		txtTongSLThuoc.setColumns(10);
		txtTongSLThuoc.setBounds(267, 87, 228, 25);
		panel_1.add(txtTongSLThuoc);
		
		txtTongSoHD = new JTextField();
		txtTongSoHD.setHorizontalAlignment(SwingConstants.RIGHT);
		txtTongSoHD.setColumns(10);
		txtTongSoHD.setBounds(267, 137, 228, 25);
		panel_1.add(txtTongSoHD);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {},
			new String[] {
				"Mã Hóa Đơn ", "Mã Nhân Viên ", "Ngày Lập ", "Tổng Tiền", "Số Lượng"
			}
		));
		JScrollPane scrollPane_5 = new JScrollPane(table );
		scrollPane_5.setBounds(27, 246, 1102, 192);
		thongke.add(scrollPane_5);
		
		JLabel lblNewLabel = new JLabel("THỐNG KÊ DOANH THU");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setForeground(new Color(128, 128, 255));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNewLabel.setBounds(100, 57, 371, 36);
		thongke.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("NGÀY :");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_1.setBounds(120, 135, 67, 25);
		thongke.add(lblNewLabel_1);
		
		final JDateChooser dateChooser = new JDateChooser();
		dateChooser.setBounds(200, 133, 175, 25);
		thongke.add(dateChooser);

// Xem thống kê			
		JButton btbcao = new JButton("Xem Báo Cáo");
		btbcao.addActionListener(new ActionListener() {				
			public void actionPerformed(ActionEvent e) {
				SimpleDateFormat sdf= new SimpleDateFormat("dd-MM-yyyy");
				String ngaylap = sdf.format(dateChooser.getDate());					
				ResultSet rs = connec.tongsoluongthuocdaban(ngaylap);		
				ResultSet rs1 = connec.tongsohoadon(ngaylap);
				ResultSet rs2 = connec.tongtien(ngaylap);
				try {		
					while(rs.next()) {
						txtTongSLThuoc.setText(rs.getString("TongLuongThuocDaBan"));						
					}
					while(rs1.next()) {
						txtTongSoHD.setText(rs1.getString("TongSoHoaDon"));
					}
					while(rs2.next()) {
						txtTongTienDaBan.setText(rs2.getString("TongTienDaBan"));
					}
				loadInformationThongKe(ngaylap);
				} catch (Exception e2) {
					e2.printStackTrace();
				}
			}
		});
		btbcao.setFont(new Font("Tahoma", Font.BOLD, 14));
		btbcao.setBounds(448, 455, 273, 42);
		thongke.add(btbcao);
	}

//-----------------------------------------------TẠO METHOD-----------------------------------------------

// Đổ dữ liệu database (tên thuốc) vào comboBox
	public void combobox() {  
		Connection con;
		DefaultComboBoxModel model=(DefaultComboBoxModel) cbbTenThuoc.getModel();
		model.removeAllElements();
		try {
			String userName = "sa";
			String password = "1234567";
			String url = "jdbc:sqlserver://LAPTOP-74BED66L\\SQLEXPRESS:1433;databaseName=QLHT";
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
				con = DriverManager.getConnection(url, userName, password );	
				
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery("select TenThuoc from Thuoc ");
			while (rs.next())
			{
				String tenThuoc = rs.getString("TenThuoc");
				cbbTenThuoc.addItem(tenThuoc);
			}
		} catch (Exception e){
	        e.printStackTrace(); 
		}			
	}	

// Load thông tin thuốc	
	private void loadInformationthuoc() {		
		ResultSet rs = connec.showthuoc();
		DefaultTableModel dtm = (DefaultTableModel) tablethuoc.getModel();
		dtm.setRowCount(0);
		try {
			while(rs.next()) {
				Vector<Object> vec = new Vector<Object>();
                vec.add(rs.getInt("mathuoc"));
                vec.add(rs.getString("tenthuoc"));
                vec.add(rs.getString("ploai"));
                vec.add(rs.getString("nhomthuoc"));
                vec.add(rs.getString("qcdonggoi"));
                vec.add(rs.getString("nsx"));
                vec.add(rs.getString("hsd"));
	            vec.add(rs.getString("dvtinh"));
	            vec.add(rs.getFloat("dongia"));
	            vec.add(rs.getString("trangthai"));
	            vec.add(rs.getString("ncc"));
	            dtm.addRow(vec);
			}
		} catch (SQLException e) {
				e.printStackTrace();
		}
	}

// Load thông tin nhân viên	
	private void loadInformationnv() {		
		ResultSet rs = connec.shownv();
		DefaultTableModel dtm1 = (DefaultTableModel) tablenhanvien .getModel();
		dtm1.setRowCount(0);		
		try {
			while(rs.next()) {
				Vector<Object> vec = new Vector<Object>();
				vec.add(rs.getInt("manv"));
				vec.add(rs.getString("hoten"));
				vec.add(rs.getString("ngaysinh"));
				vec.add(rs.getString("gioitinh"));
				vec.add(rs.getString("cccd"));
				vec.add(rs.getString("diachi"));
				vec.add(rs.getString("sdt"));					
				dtm1.addRow(vec);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}	
	
// Load thông tin khách hàng	
	private void loadInformationKH() {		
		ResultSet rs = connec.showKH();
		DefaultTableModel dtm2 = (DefaultTableModel) tablekhachhang.getModel();
		dtm2.setRowCount(0);
		try {
			while(rs.next()) {
				Vector<Object> vec = new Vector<Object>();
                vec.add(rs.getInt("makh"));
                vec.add(rs.getString("hoten"));
                vec.add(rs.getString("ngaysinh"));             
	            vec.add(rs.getString("gioitinh"));
	            vec.add(rs.getString("sdt"));
	            dtm2.addRow(vec);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
// Load thông tin hoá đơn	
	private void loadInformationHD() {		
		ResultSet rs = connec.showHD();
		DefaultTableModel dtm1 = (DefaultTableModel) tablehd.getModel();
		dtm1.setRowCount(0);		
		try {
			while(rs.next()) {
				Vector<Object> vec = new Vector<Object>();
				vec.add(rs.getString("mahd"));
				vec.add(rs.getString("nglap"));
				vec.add(rs.getString("manv"));
				vec.add(rs.getString("makh"));
				vec.add(rs.getFloat("tongtien"));			
				dtm1.addRow(vec);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

//Load thông tin chi tiết hoá đơn
	private void loadInformationCTHD(String mahd) {
		ResultSet rs1 = connec.showCTHD(mahd);
		DefaultTableModel dtm1 = (DefaultTableModel)tablecthd.getModel();
		dtm1.setRowCount(0);		
		try {
			while(rs1.next()) {
				Vector<Object> vec = new Vector<Object>();
			    vec.add(rs1.getInt("mathuoc"));
			    vec.add(rs1.getString("tenthuoc"));
			    vec.add(rs1.getInt("sl"));
				vec.add(rs1.getFloat("dongia"));			            			                   
				vec.add(rs1.getFloat("tongtien"));
				dtm1.addRow(vec);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}	
	
// Hiển thị thống kê
	private void loadInformationThongKe(String ngaylap) {
		ResultSet rs1 = connec.showtke(ngaylap);
		DefaultTableModel dtm1 = (DefaultTableModel)table.getModel();
		dtm1.setRowCount(0);		
		try {
			while(rs1.next()) {
				Vector<Object> vec = new Vector<Object>();
			    vec.add(rs1.getInt("mahd"));
			    vec.add(rs1.getString("manv"));
			    vec.add(rs1.getString("nglap"));
			    vec.add(rs1.getFloat("tongtien"));
			    vec.add(rs1.getInt("soluong"));			            			                   
			                  
			    dtm1.addRow(vec);
			}					
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}	
}
