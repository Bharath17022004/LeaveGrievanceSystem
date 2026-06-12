package com.LeaveGrievanceSystem.Controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.LeaveGrievanceSystem.DAO.DashboardDAO;
import com.LeaveGrievanceSystem.Model.Grievance;
import com.LeaveGrievanceSystem.Model.Leave;

@WebServlet("/dashboard")
public class dashboardservlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {

			HttpSession session = request.getSession(false);

			if (session == null || session.getAttribute("userId") == null) {

				response.sendRedirect("login.jsp");
				return;
			}

			int userId = (Integer) session.getAttribute("userId");

			DashboardDAO dao = new DashboardDAO();

			int leaveBalance = dao.getLeaveBalance(userId);

			int pendingLeaves = dao.getPendingLeaves(userId);

			int grievanceCount = dao.getGrievanceCount(userId);

			List<Leave> recentLeaves = dao.getRecentLeaves(userId);

			List<Grievance> recentGrievances = dao.getRecentGrievances(userId);

			request.setAttribute("leaveBalance", leaveBalance);

			request.setAttribute("pendingLeaves", pendingLeaves);

			request.setAttribute("grievanceCount", grievanceCount);

			request.setAttribute("recentLeaves", recentLeaves);

			request.setAttribute("recentGrievances", recentGrievances);

			RequestDispatcher rd = request.getRequestDispatcher("home.jsp");

			rd.forward(request, response);

		} catch (Exception e) {

			e.printStackTrace();

			throw new ServletException(e);
		}
	}
}