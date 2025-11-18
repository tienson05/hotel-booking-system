package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import bean.User;
import bean.UserStatus;
import bo.UsersBO;

@WebServlet("/signin")
public class SigninController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UsersBO userBO;

    public SigninController() {
        super();
        userBO = new UsersBO(); // khởi tạo BO
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	String action = request.getParameter("action");
        
        if ("logout".equals(action)) {
            // Xóa session
            request.getSession().invalidate();
            // Redirect về trang signin
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        
        // Nếu không phải logout, hiển thị trang signin
        request.getRequestDispatcher("/pages/signin.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String action = request.getParameter("action"); // "signin" hoặc "signup"

        if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
            request.setAttribute("error", "Email và mật khẩu không được để trống!");
            request.getRequestDispatcher("/pages/signin.jsp").forward(request, response);
            return;
        }

        if ("signin".equals(action)) {
            // Đăng nhập
            User user = userBO.getAllUsers().stream()
                            .filter(u -> email.equals(u.getEmail()) && password.equals(u.getPassword()))
                            .findFirst()
                            .orElse(null);

            if (user != null) {
                // Login thành công
                request.getSession().setAttribute("user", user);
                response.sendRedirect(request.getContextPath() + "/home"); // ví dụ trang home
            } else {
                // Login thất bại
                request.setAttribute("error", "Email hoặc mật khẩu không đúng!");
                request.getRequestDispatcher("/pages/signin.jsp").forward(request, response);
            }
        } else if ("signup".equals(action)) {
            // Đăng ký
            boolean ok = userBO.addUser(
                    request.getParameter("name"),
                    request.getParameter("phone"),
                    password,
                    email,
                    UserStatus.ACTIVE,
                    false
            );

            if (ok) {
                request.setAttribute("message", "Đăng ký thành công, hãy đăng nhập!");
            } else {
                request.setAttribute("error", "Đăng ký thất bại!");
            }
            request.getRequestDispatcher("/pages/signin.jsp").forward(request, response);
        }
    }

    @Override
    public void destroy() {
        super.destroy();
        userBO.close(); // đóng kết nối khi servlet bị hủy
    }
}
