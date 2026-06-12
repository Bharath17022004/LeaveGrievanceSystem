package com.LeaveGrievanceSystem.Controller;

import java.io.IOException;

import com.LeaveGrievanceSystem.DAO.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/approveLeave")
public class approveleaveservlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		HttpSession session = req.getSession(false);

		if (session == null || !"Admin".equals(session.getAttribute("role"))) {

			res.sendRedirect("login.jsp");
			return;
		}

		int leaveId = Integer.parseInt(req.getParameter("leaveId"));

		String action = req.getParameter("action");

		UserDAO dao = new UserDAO();

		boolean success = false;

		if ("approve".equals(action)) {

			success = dao.approveLeave(leaveId);

		} else if ("reject".equals(action)) {

			success = dao.rejectLeave(leaveId);
		}
		
		res.sendRedirect(req.getContextPath() + "/adminservlet");
	}
}