package bo;

import java.util.List;
import bean.User;
import bean.UserStatus;
import dao.UsersDAO;

public class UsersBO {

    private UsersDAO userDAO;

    public UsersBO() {
        this.userDAO = new UsersDAO(); // tạo DAO bên trong
    }

    // Thêm user mới với validate cơ bản
    public boolean addUser(String name, String phone, String password, String email, UserStatus status, boolean booked) {
        if (name == null || name.isEmpty() || password == null || password.isEmpty()) {
            System.out.println("Tên và mật khẩu không được để trống!");
            return false;
        }
        User user = new User(0, name, phone, password, email, status, booked);
        return userDAO.insert(user);
    }

    // Cập nhật user
    public boolean updateUser(int id, String name, String phone, String password, String email, UserStatus status, boolean booked) {
        User existingUser = userDAO.getById(id);
        if (existingUser == null) {
            System.out.println("User không tồn tại!");
            return false;
        }
        existingUser.setName(name);
        existingUser.setPhone(phone);
        existingUser.setPassword(password);
        existingUser.setEmail(email);
        existingUser.setStatus(status);
        existingUser.setBooked(booked);
        return userDAO.update(existingUser);
    }

    // Xóa user theo ID
    public boolean deleteUser(int id) {
        User existingUser = userDAO.getById(id);
        if (existingUser == null) {
            System.out.println("User không tồn tại!");
            return false;
        }
        return userDAO.delete(id);
    }

    // Lấy user theo ID
    public User getUserById(int id) {
        return userDAO.getById(id);
    }

    // Lấy tất cả user
    public List<User> getAllUsers() {
        return userDAO.getAll();
    }

    // Đóng DAO (và connection)
    public void close() {
        userDAO.close();
    }
}
