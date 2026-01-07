package qliHieuThuoc;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class XuLi {
	private Connection connec=null;
	private Statement stmt=null;
	private ResultSet rs=null;
	private PreparedStatement pre=null;
	private ResultSet rs1=null;
	
	
	public XuLi() {
		try {
			String userName = "sa";
			String password = "1234567";
			String url = "jdbc:sqlserver://LAPTOP-74BED66L\\SQLEXPRESS:1433;databaseName=QLHT";
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			connec = DriverManager.getConnection(url,userName,password);
		} catch (Exception e) {
			System.out.println("Connected error");
		}
	}

//----------------------------------------------ACCOUNT----------------------------------------------
	public void newAccount(String tenDangNhap, String matKhau, String chucVu, String ques, String ans) {
		try {
			pre=connec.prepareStatement("INSERT INTO ACCOUNT VALUES(?,?,?,?,?)");
			pre.setString(1,tenDangNhap);
			pre.setString(2,matKhau);
			pre.setString(3,chucVu);
			pre.setString(4,ques);
			pre.setString(5,ans);
			
			pre.executeUpdate();
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}		
	
//----------------------------------------------THUỐC----------------------------------------------
// Hiển thị thuốc
	public ResultSet showthuoc() {
			try {
				stmt = connec.createStatement();
				rs = stmt.executeQuery("SELECT * FROM THUOC");
				return rs;
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return null;
		}
// Thêm thuốc	
	public void themthuoc(int mathuoc, String tenthuoc,String ploai,String nhomthuoc,
						String qcdonggoi,String nsx,String hsd,String dvtinh,
		            	float dongia,String trangthai,String ncc) {
		try {
			pre=connec.prepareStatement("INSERT INTO THUOC VALUES(?,?,?,?,?,?,?,?,?,?,?)");
			pre.setInt(1,mathuoc);
			pre.setString(2,tenthuoc);
			pre.setString(3,ploai);
			pre.setString(4,nhomthuoc);
			pre.setString(5,qcdonggoi);
			pre.setString(6,nsx);
			pre.setString(7,hsd);
			pre.setString(8,dvtinh);
			pre.setFloat(9, dongia);
			pre.setString(10,trangthai);
			pre.setString(11,ncc);
			
			pre.executeUpdate();	
		} catch (Exception e) {
			e.printStackTrace();
		}
	}	
// Xoá thuốc	
	public  void xoathuoc(int mathuoc) {
		try {
			PreparedStatement stmt = connec.prepareStatement("DELETE from THUOC where mathuoc= ?");	
			stmt.setInt(1, mathuoc);
			stmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();	
		}
	}
// Sửa thông tin thuốc	
	public void suathuoc(int mathuoc, String tenthuoc,String ploai,String nhomthuoc,
						String qcdonggoi,String nsx,String  hsd,String dvtinh,
						float dongia,String trangthai,String ncc) {
		try {
			PreparedStatement stmt1 = connec.prepareStatement("UPDATE THUOC SET tenthuoc=?, ploai=?, nhomthuoc=?, qcdonggoi=?, nsx=?, hsd=?, dvtinh=?, dongia=?, trangthai=?, ncc =? WHERE mathuoc = ?");	
			stmt1.setInt(11, mathuoc);
			stmt1.setString(1, tenthuoc);
			stmt1.setString(2, ploai);
			stmt1.setString(3, nhomthuoc);
			stmt1.setString(4, qcdonggoi);
			stmt1.setString(5, nsx);
			stmt1.setString(6, hsd);
			stmt1.setString(7, dvtinh);
			stmt1.setFloat(8, dongia);
			stmt1.setString(9, trangthai);
			stmt1.setString(10, ncc);
			
			stmt1.executeUpdate();
		} catch (Exception e) {}
	}
// Tìm kiếm thuốc
	public  ResultSet timtheoma(int mathuoc) {
		try {
			stmt = connec.createStatement();
			rs1 = stmt.executeQuery("SELECT * FROM THUOC WHERE mathuoc='" + mathuoc + "'");
		    return rs1;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
//----------------------------------------------NHÂN VIÊN----------------------------------------------
// Hiển thị nhân viên
	public ResultSet shownv() {
		try {
			stmt = connec.createStatement();
			rs = stmt.executeQuery("SELECT * FROM NHANVIEN");
			return rs;			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
// Thêm nhân viên
	public void themnv(String manv,String hoten,String ngaysinh,String gioitinh,String cccd,String diachi, int sdt) {
		try {
			PreparedStatement pr = connec.prepareStatement("INSERT INTO NHANVIEN VALUES(?,?,?,?,?,?,?)");
			pr.setString(1, manv);
			pr.setString(2, hoten);
			pr.setString(3, ngaysinh);
			pr.setString(4, gioitinh);
			pr.setString(5, cccd);
			pr.setString(6, diachi);
			pr.setInt(7, sdt);
			pr.executeUpdate();		
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}
// Xoá nhân viên
	public  void xoanv(String manv) {
		try {
			PreparedStatement stmt = connec.prepareStatement("DELETE from NHANVIEN where manv= ?");	
			stmt.setString(1, manv);
			stmt.executeUpdate();	
		} catch (Exception e) {
			e.printStackTrace();			
		}		
	}
// Sửa thông tin nhân viên
	public void suanv(String manv,String hoten,String ngaysinh,String gioitinh,
						String cccd, String diachi, int sdt) {
		PreparedStatement pr;
		try {
			pr = connec.prepareStatement("UPDATE NHANVIEN SET hoten=?, ngaysinh=?, gioitinh=?, cccd=?, diachi=?, sdt=? WHERE manv=?");
			pr.setString(7, manv);
			pr.setString(1, hoten);
			pr.setString(2, ngaysinh);
			pr.setString(3, gioitinh);
			pr.setString(4, cccd);
			pr.setString(5, diachi);
			pr.setInt(6, sdt);
			pr.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
// Tìm nhân viên
	 public ResultSet timnv(String manv) {
		 try {
			stmt = connec.createStatement();
			rs1=stmt.executeQuery("SELECT * FROM NHANVIEN WHERE  manv='" + manv +"'" );
			return rs1;
		} catch (Exception e) {}
		return null;
	 }

	 
//----------------------------------------------KHÁCH HÀNG----------------------------------------------
// Hiển thị khách hàng
	public ResultSet showKH() {
		try {
			stmt = connec.createStatement();
			rs = stmt.executeQuery("SELECT * FROM KHACHHANG");
			return rs;			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
// Thêm khách hàng
	public void themKH(int makh,String hoten,String ngaysinh,String gioitinh, String sdt) {
		try {
			PreparedStatement pr = connec.prepareStatement("INSERT INTO KHACHHANG VALUES(?,?,?,?,?)");
			pr.setInt(1, makh);
			pr.setString(2, hoten);
			pr.setString(3, ngaysinh);
			pr.setString(4, gioitinh);
			pr.setString(5, sdt);
			pr.executeUpdate();	
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}
// Xoá khách hàng
	public  void xoaKH(int makh) {
		try {
			PreparedStatement stmt = connec.prepareStatement("DELETE from KHACHHANG where MaKH = ?");	
			stmt.setInt(1, makh);
			stmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();			
		}		
	}
// Sửa thông tin khách hàng
	public void suaKH(int makh,String hoten,String ngaysinh,String gioitinh, String sdt) {
		PreparedStatement pr;
		try {
			pr = connec.prepareStatement("UPDATE KHACHHANG SET hoten=?, ngaysinh=?, gioitinh=?, sdt=? WHERE makh=?");
			pr.setInt(5, makh);
			pr.setString(1, hoten);
			pr.setString(2, ngaysinh);
			pr.setString(3, gioitinh);
			pr.setString(4, sdt);
			pr.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
// Tìm khách hàng
	 public ResultSet timKH(int makh) {
		 try {
			stmt = connec.createStatement();
			rs1=stmt.executeQuery("SELECT * FROM KHACHHANG WHERE makh='" + makh +"'" );
			return rs1;
		} catch (Exception e) {}
		return null;
	 }

	 
//----------------------------------------------HOÁ ĐƠN----------------------------------------------	 
// Hiển thị hoá đơn
	 public ResultSet showHD() {
		try {
			stmt = connec.createStatement();
			rs = stmt.executeQuery("SELECT * FROM HOADON");
			return rs;
				
		} catch (Exception e) {
			e.printStackTrace();
		}
			return null;
	}
// Thêm hoá đơn	 
	public void themHD(String mahd, String ngaylap, String manv, int makh, float tongtien) {
		try {
			PreparedStatement pre = connec.prepareStatement("INSERT INTO HOADON VALUES(?,?,?,?,?)");
			pre.setString(1, mahd);
			pre.setString(2, ngaylap);
			pre.setString(3, manv);
			pre.setInt(4, makh);
			pre.setFloat(5, tongtien);
			pre.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
// Xoá hoá đơn	
	public void xoaHD(String mahd) {
		try {
			PreparedStatement pre =connec.prepareStatement("DELETE FROM HOADON WHERE MaHD = ?");
			pre.setString(1, mahd);
			pre.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
// Tìm hoá đơn
	public ResultSet timHD(String mahd) {
		try {
			stmt = connec.createStatement();
			rs = stmt.executeQuery("SELECT * FROM HOADON where MaHD = '"+ mahd +"'");
			return rs;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
//----------------------------------------------CHI TIẾT HOÁ ĐƠN----------------------------------------------
	 
	 public ResultSet showCTHD(String mahd) {
			try {				
				stmt = connec.createStatement();
				rs1 = stmt.executeQuery("SELECT * FROM CT_HOADON where MaHD = '"+ mahd +"'");
				return rs1;				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return null;
		}
	 
	 public void themCTHD(String mahd,int mathuoc,float dongia, int sl, float tongtien, String tenthuoc) {
		 try {
			PreparedStatement pr = connec.prepareStatement("INSERT INTO CT_HOADON VALUES(?,?,?,?,?,?)");
			pr.setString(1, mahd);
			pr.setInt(2, mathuoc);
			pr.setFloat(3, dongia);
			pr.setInt(4, sl);
			pr.setFloat(5, tongtien);
			pr.setString(6, tenthuoc);
			pr.executeUpdate();	
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}
	 
	 public void xoaCTHD(String mahd) {
		try {
			PreparedStatement pr = connec.prepareStatement("DELETE FROM CT_HOADON WHERE MaHD = ?" );
			pr.setString(1, mahd);
			pr.executeUpdate();	
		} catch (Exception e) {
			e.printStackTrace();
		}			
	}

//----------------------------------------------THỐNG KÊ----------------------------------------------	 
	
// Thống kê tổng số thuốc đã bán
	public ResultSet tongsoluongthuocdaban(String ngaylap) {
		try {			
			PreparedStatement pr = connec.prepareStatement("select sum(sl) as TongLuongThuocDaBan from CT_HOADON, HOADON where CT_HOADON.mahd = HOADON.mahd and nglap=?");
			pr.setString(1, ngaylap);
			ResultSet rs = pr.executeQuery();
			return rs;	
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;		 		
	}

// Thống kê số hoá đơn
	 public ResultSet tongsohoadon(String ngaylap) {
		try {	
			PreparedStatement pr = connec.prepareStatement("select COUNT(mahd) as TongSoHoaDon from HOADON where nglap=?");
			pr.setString(1, ngaylap);
			ResultSet rs1 = pr.executeQuery();
			return rs1;		 	
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;	 		
	}

// Thống kê tổng tiền
	 public ResultSet tongtien(String ngaylap) {
		try {		
			PreparedStatement pr = connec.prepareStatement("select sum(tongtien) as TongTienDaBan from HOADON where nglap=?");
			pr.setString(1, ngaylap);
			ResultSet rs2 = pr.executeQuery();		
			return rs2;			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null; 		
	}

// Hiển thị thống kê
	public ResultSet showtke(String ngaylap) {
		try {
			stmt = connec.createStatement();
			rs = stmt.executeQuery("select mahd, HOADON.manv, nglap, HOADON.tongtien,(select sum(sl) from CT_HOADON where CT_HOADON.mahd = HOADON.mahd) as SoLuong from HOADON where nglap='"+ ngaylap +"'");			
			return rs;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}


	
	
