/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import model.KhachHang;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KhachHangDAO {
    // Lấy danh sách tất cả khách hàng
    public List<KhachHang> getAllKhachHang() {
        List<KhachHang> list = new ArrayList<>();
        String sql = "SELECT MaKH, TenKH, SDT, DiaChi FROM khachhang";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                KhachHang kh = new KhachHang(
                        rs.getInt("MaKH"),
                        rs.getString("TenKH"),
                        rs.getString("SDT"),
                        rs.getString("DiaChi")
                );
                list.add(kh);
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy danh sách khách hàng: " + e.getMessage());
        }
        return list;
    }

    // Thêm khách hàng mới
    public boolean insertKhachHang(KhachHang kh) {
        String sql = "INSERT INTO khachhang (TenKH, SDT, DiaChi) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kh.getTenKH());
            ps.setString(2, kh.getSdt());
            ps.setString(3, kh.getDiaChi());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi khi thêm khách hàng: " + e.getMessage());
            return false;
        }
    }

    // Cập nhật khách hàng
    public boolean updateKhachHang(KhachHang kh) {
        String sql = "UPDATE khachhang SET TenKH=?, SDT=?, DiaChi=? WHERE MaKH=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kh.getTenKH());
            ps.setString(2, kh.getSdt());
            ps.setString(3, kh.getDiaChi());
            ps.setInt(4, kh.getMaKH());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi khi cập nhật khách hàng: " + e.getMessage());
            return false;
        }
    }

    // Xóa khách hàng theo ID
    public boolean deleteKhachHang(int maKH) {
        String sql = "DELETE FROM khachhang WHERE MaKH=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maKH);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Lỗi khi xóa khách hàng: " + e.getMessage());
            return false;
        }
    }

    // Tìm kiếm khách hàng theo tên
    public List<KhachHang> searchKhachHangByName(String keyword) {
        List<KhachHang> list = new ArrayList<>();
        String sql = "SELECT MaKH, TenKH, SDT, DiaChi FROM khachhang WHERE TenKH LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                KhachHang kh = new KhachHang(
                        rs.getInt("MaKH"),
                        rs.getString("TenKH"),
                        rs.getString("SDT"),
                        rs.getString("DiaChi")
                );
                list.add(kh);
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi tìm kiếm khách hàng: " + e.getMessage());
        }
        return list;
    }
    
}
