/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stanford_qlsinhvien_j0725;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dangquang16
 */
public class NguoiDungBusiness {
    
     /**
     * Hàm lấy thông tin tài khoản theo tên đăng nhập
     * @return 
     */
    public NguoiDung kiemTraDangNhap(String tenDangNhap)
    {
        NguoiDung objUser = null;
        Connection conn = null;
            
        try {
 
            conn = DataProvider.ketNoi();
            
            //Tạo 1 công việc
            Statement comm = conn.createStatement();
            
            //Thực hiện và lấy kết quả từ câu lệnh truy vấn
            ResultSet rs = comm.executeQuery("Select * from NguoiDung where TenDangNhap = '" + tenDangNhap + "'");
            
            //Đọc từng dòng dữ liệu
            while(rs.next())
            {
                objUser = new NguoiDung();
                
                //Gán giá trị cho các thuộc tính
                objUser.setId(rs.getInt("Id"));
                objUser.setTenDangNhap(rs.getString("TenDangNhap"));
                objUser.setMatKhau(rs.getString("MatKhau"));
                objUser.setHoTen(rs.getString("HoTen"));
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(ChuyenKhoaBusiness.class.getName()).log(Level.SEVERE, null, ex);
        }
        finally
        {
            try {
                //Đóng kết nối
                conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(ChuyenKhoaBusiness.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
            
        return objUser;
    }
}
