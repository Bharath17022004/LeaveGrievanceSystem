package com.LeaveGrievanceSystem.Controller;

import java.io.IOException;

import com.LeaveGrievanceSystem.DAO.UserDAO;
import com.LeaveGrievanceSystem.Model.Leave;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/applyleave")
public class applyleave extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("userId") == null) {
		    response.sendRedirect("login.jsp");
		    return;
		}

		int userId = (Integer) session.getAttribute("userId");

		Leave leave = new Leave();

		leave.setUserId(userId);

		leave.setLeaveType(request.getParameter("leaveType"));
		leave.setFromDate(request.getParameter("fromDate"));
		leave.setToDate(request.getParameter("toDate"));
		leave.setReason(request.getParameter("reason"));
		leave.setStatus("Pending");

		UserDAO dao = new UserDAO();

		dao.applyLeave(leave);

		response.sendRedirect("leavehistory");
	}
}