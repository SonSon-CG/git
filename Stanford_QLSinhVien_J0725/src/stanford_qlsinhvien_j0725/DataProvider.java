/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stanford_qlsinhvien_j0725;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author dangquang16
 */
public class DataProvider {
    
    private static SinhVienBusiness _sinhVienBus = null;
    
    /**
     * Hàm tạo ra đối tượng thuộc lớp SinhVienBusiness để có thể sử dụng ở nhiều nơi
     * @return 
     */
    public static SinhVienBusiness getSinhVienBus()
    {
        if(_sinhVienBus == null)
        {
            _sinhVienBus = new SinhVienBusiness();
        }
        
        return _sinhVienBus;
    }
    
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    //Khai báo db cần làm việc
    private static final String DATABASE_LINK = "jdbc:mysql://localhost:3306/j072501cb?allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8&useSSL=false";
    
    /**
     * Hàm kết nối đến db cần làm việc
     * @return 
     */
    public static Connection ketNoi()
    {
        Connection conn = null;
            
        try {
           
            Class.forName(JDBC_DRIVER);
            
            //Tạo đối tượng kết nối
            conn = DriverManager.getConnection(DATABASE_LINK, "root", "Stanford");
            
        } catch (ClassNotFoundException ex) {
              System.err.println("Không tìm thấy driver của MySQL. Chi tiết: " + ex.getMessage());
        } catch (SQLException ex) {
            System.err.println("Không kết nối được đến MySQL. Chi tiết: " + ex.getMessage());
        }
        
        return conn;
        
    }
}
