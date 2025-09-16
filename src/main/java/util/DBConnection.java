package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Thông tin kết nối
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=QuanLyGiatUi;encrypt=false;trustServerCertificate=true;";
    private static final String USER = "sa"; // user SQL Server
    private static final String PASS = "sa"; // mật khẩu của user

    // Hàm lấy kết nối
    public static Connection getConnection() {
        try {
            // Nạp driver
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            // Kết nối CSDL
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Không tìm thấy driver JDBC: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            // THAY ĐỔI Ở ĐÂY: in thông báo và trả về null (không để chương trình crash)
            System.out.println("⚠️ Lỗi kết nối CSDL ): " + e.getMessage());
            return null;
        }
    }
    
    // Hàm test kết nối
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Kết nối SQL Server thành công!");
        } else {
            System.out.println("❌ Kết nối SQL Server thất bại! (Có thể SQL chưa chạy hoặc sai tài khoản)");
        }
    }
}
