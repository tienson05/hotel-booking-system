package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/home")
public class HomeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public HomeController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("action");
		System.out.println(action);
		String contentPage = "/pages/welcome.jsp";
		if ("room".equals(action)) {
	        contentPage = "/pages/room.jsp";
	    } else if ("about".equals(action)) {
	        contentPage = "/pages/about.jsp";
	    } else if ("service".equals(action)) {
	        contentPage = "/pages/service.jsp";
	    } else if ("contact".equals(action)) {
	        contentPage = "/pages/contact.jsp";
	    }

	    request.setAttribute("contentPage", contentPage);
	    request.getRequestDispatcher("/pages/home.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
