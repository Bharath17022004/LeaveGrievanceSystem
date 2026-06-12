package com.LeaveGrievanceSystem.Controller;

import java.io.IOException;
import java.util.List;

import com.LeaveGrievanceSystem.DAO.UserDAO;
import com.LeaveGrievanceSystem.Model.Leave;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/leavehistory")
public class leavehistory extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			HttpSession session = request.getSession(false);

			if (session == null || session.getAttribute("userId") == null) {

				response.sendRedirect("login.jsp");
				return;
			}

			int userId = (Integer) session.getAttribute("userId");

			UserDAO dao = new UserDAO();

			List<Leave> leaves = dao.getLeaveHistory(userId);

			request.setAttribute("leaves", leaves);

			RequestDispatcher rd = request.getRequestDispatcher("leavehistory.jsp");

			rd.forward(request, response);

		} catch (Exception e) {

			e.printStackTrace();

			throw new ServletException(e);
		}
	}

}
