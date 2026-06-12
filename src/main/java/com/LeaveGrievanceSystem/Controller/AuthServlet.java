package com.LeaveGrievanceSystem.Controller;

import com.LeaveGrievanceSystem.DAO.UserDAO;
import com.LeaveGrievanceSystem.Model.User;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")

public class AuthServlet extends HttpServlet {
	private UserDAO userdao = new UserDAO();

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty() || password == null
				|| password.trim().isEmpty()) {

			request.setAttribute("error", "All fields required");

			request.getRequestDispatcher("/register.jsp").forward(request, response);

			return;
		}

		User user = new User();
		user.setName(name);
		user.setEmail(email);
		user.setPassword(password);
		user.setRole("EMPLOYEE");

		boolean status = userdao.register(user);
		System.out.println(status);
		
		if (status) {


			response.sendRedirect(request.getContextPath() + "/login.jsp");

		} else {

			request.setAttribute("error", "Registration Failed");

			request.getRequestDispatcher("/register.jsp").forward(request, response);
		}
	}

}
