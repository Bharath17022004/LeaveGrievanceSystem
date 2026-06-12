package com.LeaveGrievanceSystem.Controller;

import java.io.IOException;

import com.LeaveGrievanceSystem.DAO.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminservlet")
public class adminservlet extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		HttpSession session = req.getSession(false);
		if (session == null || !"Admin".equals(session.getAttribute("role"))) {

			res.sendRedirect("login.jsp");
			return;
		}

		UserDAO dao = new UserDAO();

		req.setAttribute("getPendingLeaves", dao.getPendingLeaves());
		req.getRequestDispatcher("AdminDashboard.jsp").forward(req, res);
	}
}