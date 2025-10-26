/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stanford_qlsinhvien_j0725;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dangquang16
 */
public class ChuyenKhoaBusiness {
    
    /**
     * Hàm lấy danh sách khoa trong hệ thống
     * @return 
     */
    public List<ChuyenKhoa> layDanhSach()
    {
        List<ChuyenKhoa> lstKhoa = new ArrayList();
        Connection conn = null;
            
        try {
 
            conn = DataProvider.ketNoi();
            
            //Tạo 1 công việc
            Statement comm = conn.createStatement();
            
            //Thực hiện và lấy kết quả từ câu lệnh truy vấn
            ResultSet rs = comm.executeQuery("Select MaKhoa, TenKhoa from ChuyenKhoa");
            
            ChuyenKhoa objKhoa = null;
            
            //Đọc từng dòng dữ liệu
            while(rs.next())
            {
                objKhoa = new ChuyenKhoa();
                
                //Gán giá trị cho các thuộc tính
                objKhoa.setMaKhoa(rs.getString("MaKhoa"));
                objKhoa.setTenKhoa(rs.getString("TenKhoa"));
                
                
                //Thêm vào danh sách
                lstKhoa.add(objKhoa);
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
            
        return lstKhoa;
    }
    
    /**
     * Hàm lấy chi tiết khoa theo mã
     * @param maKhoa
     * @return 
     */
    public ChuyenKhoa layChiTiet(String maKhoa)
    {
        ChuyenKhoa objKhoa = null;
        Connection conn = null;
            
        try {
 
            conn = DataProvider.ketNoi();
            
            //Tạo 1 công việc
            Statement comm = conn.createStatement();
            
            //Thực hiện và lấy kết quả từ câu lệnh truy vấn
            ResultSet rs = comm.executeQuery("Select * from ChuyenKhoa where MaKhoa = '" + maKhoa + "'");
            
            
            
            //Đọc từng dòng dữ liệu
            while(rs.next())
            {
                objKhoa = new ChuyenKhoa();
                
                //Gán giá trị cho các thuộc tính
                objKhoa.setMaKhoa(rs.getString("MaKhoa"));
                objKhoa.setTenKhoa(rs.getString("TenKhoa"));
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
            
        return objKhoa;
    }
}
