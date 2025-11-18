package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import bean.User;
import bean.UserStatus;

public class UsersDAO {

	private static final String URL = "jdbc:mysql://localhost:3306/hotel?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Connection conn;

    // Constructor khởi tạo kết nối
    public UsersDAO() {
    	try {
    	    Class.forName("com.mysql.cj.jdbc.Driver");
    	    this.conn = DriverManager.getConnection(URL, USER, PASSWORD);

    	    if (this.conn != null) {
    	        System.out.println("Kết nối DB thành công!");
    	    } else {
    	        System.out.println("Kết nối DB thất bại: conn null");
    	    }
    	} catch (ClassNotFoundException | SQLException e) {
    	    System.out.println("Lỗi khi kết nối DB");
    	    e.printStackTrace();
    	}
    }

    // Thêm user mới
    public boolean insert(User user) {
        String sql = "INSERT INTO `user` (name, phone, password, email, status, booked) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getPhone());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getStatus().name());
            ps.setBoolean(6, user.isBooked());
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Cập nhật thông tin user
    public boolean update(User user) {
        String sql = "UPDATE `user` SET name = ?, phone = ?, password = ?, email = ?, status = ?, booked = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getPhone());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getStatus().name());
            ps.setBoolean(6, user.isBooked());
            ps.setInt(7, user.getId());
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Xóa user theo ID
    public boolean delete(int id) {
        String sql = "DELETE FROM `user` WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Lấy user theo ID
    public User getById(int id) {
        String sql = "SELECT * FROM `user` WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToUser(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Lấy tất cả user
    public List<User> getAll() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM `user`";
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(mapResultSetToUser(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Hàm tiện ích chuyển ResultSet sang User
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        String phone = rs.getString("phone");
        String password = rs.getString("password");
        String email = rs.getString("email");
        String statusStr = rs.getString("status");
        boolean booked = rs.getBoolean("booked");

        UserStatus status = statusStr != null ? UserStatus.valueOf(statusStr) : null;

        return new User(id, name, phone, password, email, status, booked);
    }
    
    public void close() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
