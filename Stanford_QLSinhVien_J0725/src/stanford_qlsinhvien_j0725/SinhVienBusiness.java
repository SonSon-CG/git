/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stanford_qlsinhvien_j0725;

import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author dangquang16
 */
public class SinhVienBusiness {
    
    
    /**
     * Hàm lấy danh sách sinh viên trong hệ thống
     * @return 
     */
    public List<SinhVien> layDanhSach()
    {
        List<SinhVien> lstSinhVien = new ArrayList();
        Connection conn = null;
            
        try {
 
            conn = DataProvider.ketNoi();
            
            //Tạo 1 công việc
            Statement comm = conn.createStatement();
            
            //Thực hiện và lấy kết quả từ câu lệnh truy vấn
            ResultSet rs = comm.executeQuery("Select MaSV, HoTen, GioiTinh, NgaySinh, DienThoai, Email, DiaChi, MaKhoa from SinhVien");
            
            SinhVien objSV = null;
            
            //Đọc từng dòng dữ liệu
            while(rs.next())
            {
                objSV = new SinhVien();
                
                //Gán giá trị cho các thuộc tính
                objSV.setMaSV(rs.getString("MaSV"));
                objSV.setHoTen(rs.getString("HoTen"));
                objSV.setDienThoai(rs.getString("DienThoai"));
                objSV.setEmail(rs.getString("Email"));
                objSV.setDiaChi(rs.getString("DiaChi"));
                objSV.setGioiTinh(rs.getInt("GioiTinh"));
                objSV.setNgaySinh(rs.getDate("NgaySinh"));
                objSV.setMaKhoa(rs.getString("MaKhoa"));
                
                //Thêm vào danh sách
                lstSinhVien.add(objSV);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(SinhVienBusiness.class.getName()).log(Level.SEVERE, null, ex);
        }
        finally
        {
            try {
                //Đóng kết nối
                conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(SinhVienBusiness.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
            
        return lstSinhVien;
    }
    
   /**
    * Hàm tìm kiếm thông tin
    * @param tuKhoa
    * @param maKhoa
    * @return 
    */
   public List<SinhVien> timKiemSinhVien(String tuKhoa, String maKhoa)
    {
        List<SinhVien> lstSinhVien = new ArrayList();
        
        Connection conn = null;
            
        try {
 
            conn = DataProvider.ketNoi();
            
            //Tạo 1 công việc
            Statement comm = conn.createStatement();
            
            String strSQL = "Select MaSV, HoTen, GioiTinh, NgaySinh, DienThoai, Email, DiaChi, MaKhoa from SinhVien where 1=1";
            
            if(!tuKhoa.isEmpty())
            {
                strSQL += " AND (MaSV = '" + tuKhoa + "' OR HoTen like '%" + tuKhoa + "%' OR DienThoai like '%" + tuKhoa + "%')";
            }
            
            if(!maKhoa.isEmpty())
            {
                strSQL += String.format(" AND MaKhoa = '%s'", maKhoa);
            }
            
            //Thực hiện và lấy kết quả từ câu lệnh truy vấn
            ResultSet rs = comm.executeQuery(strSQL);
            
            SinhVien objSV = null;

            
            //Đọc từng dòng dữ liệu
            while(rs.next())
            {
                objSV = new SinhVien();
                
                //Gán giá trị cho các thuộc tính
                objSV.setMaSV(rs.getString("MaSV"));
                objSV.setHoTen(rs.getString("HoTen"));
                objSV.setDienThoai(rs.getString("DienThoai"));
                objSV.setEmail(rs.getString("Email"));
                objSV.setDiaChi(rs.getString("DiaChi"));
                objSV.setGioiTinh(rs.getInt("GioiTinh"));
                objSV.setNgaySinh(rs.getDate("NgaySinh"));
                objSV.setMaKhoa(rs.getString("MaKhoa"));
                
                //Thêm vào danh sách
                lstSinhVien.add(objSV);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(SinhVienBusiness.class.getName()).log(Level.SEVERE, null, ex);
        }
        finally
        {
            try {
                //Đóng kết nối
                conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(SinhVienBusiness.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
            
        return lstSinhVien;
    }
   
   
    
    /**
     * Lấy thông tin chi tiết của sv theo mã
     * @param maSV, Mã sv cần lấy
     * @return Thông tin chi tiết của sv
     */
    public SinhVien layChiTietTheoMa(String maSV)
    {
        SinhVien objSV = null;
        Connection conn = null;
            
        try {
 
            conn = DataProvider.ketNoi();
            
            //Tạo 1 công việc
            Statement comm = conn.createStatement();
            
            //Thực hiện và lấy kết quả từ câu lệnh truy vấn
            ResultSet rs = comm.executeQuery("Select MaSV, HoTen, GioiTinh, NgaySinh, DienThoai, Email, DiaChi, MaKhoa from SinhVien where MaSV = '" + maSV + "'");
            
            
            //Đọc từng dòng dữ liệu
            while(rs.next())
            {
                objSV = new SinhVien();
                
                //Gán giá trị cho các thuộc tính
                objSV.setMaSV(rs.getString("MaSV"));
                objSV.setHoTen(rs.getString("HoTen"));
                objSV.setDienThoai(rs.getString("DienThoai"));
                objSV.setEmail(rs.getString("Email"));
                objSV.setDiaChi(rs.getString("DiaChi"));
                  objSV.setGioiTinh(rs.getInt("GioiTinh"));
                objSV.setNgaySinh(rs.getDate("NgaySinh"));
                objSV.setMaKhoa(rs.getString("MaKhoa"));
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(SinhVienBusiness.class.getName()).log(Level.SEVERE, null, ex);
        }
        finally
        {
            try {
                //Đóng kết nối
                conn.close();
            } catch (SQLException ex) {
                System.err.println("Có lỗi khi đóng kết nối đến MySQL. Chi tiết: " + ex.getMessage());
            }
        }
            
        
        return objSV;
    }
    
     
    /**
     * Hàm thêm mới thông tin sinh viên
     * @param objSV, Đối tượng sv cần thêm vào hệ thống
     * @return True nếu thêm thành công, False nếu thất bại
     */
    public boolean themMoi(SinhVien objSV)
    {
        
        boolean ketQua = false;
            
        Connection conn = null;
            
        try {
            
            conn = DataProvider.ketNoi();
            
            //Khai báo câu lệnh hay công việc cần thực hiện
            String strInsert = "Insert into SinhVien(MaSV, HoTen, DienThoai, Email, DiaChi, GioiTinh, NgaySinh, MaKhoa) values(?,?,?,?,?,?,?,?);";
            
            PreparedStatement comm = conn.prepareStatement(strInsert);
            
            //Gán giá trị cho các tham số
            comm.setString(1, objSV.getMaSV());
            comm.setString(2, objSV.getHoTen());
            comm.setString(3, objSV.getDienThoai());
            comm.setString(4, objSV.getEmail());
            comm.setString(5, objSV.getDiaChi());
            comm.setInt(6, objSV.getGioiTinh());
            comm.setDate(7, new Date(objSV.getNgaySinh().getTime()));
            comm.setString(8, objSV.getMaKhoa());
            
            //Thực hiện công việc insert, update, delete,...
            ketQua = comm.executeUpdate() > 0;

        } catch (SQLException ex) {
            Logger.getLogger(SinhVienBusiness.class.getName()).log(Level.SEVERE, null, ex);
        }
        finally
        {
            try {
                //Đóng kết nối
                conn.close();
            } catch (SQLException ex) {
                System.err.println("Có lỗi khi đóng kết nối đến MySQL. Chi tiết: " + ex.getMessage());
            }
        }
        
        return ketQua;
    }
    
    /**
     * Hàm cập nhật sửa đổi thông tin
     * @param objSV, Đối tượng sinh viên chứa các thông tin cần cập nhật lại
     * @return True nếu thành công, False nếu thất bại
     */
    public boolean capNhat(SinhVien objSV)
    {
       boolean ketQua = false;
            
        Connection conn = null;
            
        try {
            
            conn = DataProvider.ketNoi();
            
            //Khai báo câu lệnh hay công việc cần thực hiện
            String strUpdate = "Update SinhVien set HoTen=?, DienThoai=?, Email = ?, DiaChi = ?, GioiTinh = ?, NgaySinh = ?, MaKhoa = ? where MaSV = ?";
            
            PreparedStatement comm = conn.prepareStatement(strUpdate);
            
            //Gán giá trị cho các tham số
            comm.setString(1, objSV.getHoTen());
            comm.setString(2, objSV.getDienThoai());
            comm.setString(3, objSV.getEmail());
            comm.setString(4, objSV.getDiaChi()); 
             comm.setInt(5, objSV.getGioiTinh());
            comm.setDate(6, new Date(objSV.getNgaySinh().getTime()));
            comm.setString(7, objSV.getMaKhoa());
            comm.setString(8, objSV.getMaSV());
            
            //Thực hiện công việc insert, update, delete,...
            ketQua = comm.executeUpdate() > 0;
        } catch (SQLException ex) {
            Logger.getLogger(SinhVienBusiness.class.getName()).log(Level.SEVERE, null, ex);
        }
        finally
        {
            try {
                //Đóng kết nối
                conn.close();
            } catch (SQLException ex) {
                System.err.println("Có lỗi khi đóng kết nối đến MySQL. Chi tiết: " + ex.getMessage());
            }
        }
        
        return ketQua;
    }
    
    /**
     * Hàm xóa thông tin sinh viên theo mã
     * @param maSV, Mã sv cần xóa
     * @return True nếu xóa thành công, False nếu thất bại
     */
    public boolean xoa(String maSV)
    {
        boolean ketQua = false;
            
        Connection conn = null;
            
        try {
            
            conn = DataProvider.ketNoi();
            
            //Khai báo câu lệnh hay công việc cần thực hiện
            String strDelete = "Delete from SinhVien where MaSV = ?";
            
            PreparedStatement comm = conn.prepareStatement(strDelete);
            
            //Gán giá trị cho các tham số
            comm.setString(1, maSV);
            
            //Thực hiện công việc insert, update, delete,...
            ketQua = comm.executeUpdate() > 0;

        } catch (SQLException ex) {
            Logger.getLogger(SinhVienBusiness.class.getName()).log(Level.SEVERE, null, ex);
        }
        finally
        {
            try {
                //Đóng kết nối
                conn.close();
            } catch (SQLException ex) {
                System.err.println("Có lỗi khi đóng kết nối đến MySQL. Chi tiết: " + ex.getMessage());
            }
        }
        
        return ketQua;
    }
}
