package com.LeaveGrievanceSystem.Controller;

import java.io.IOException;

import com.LeaveGrievanceSystem.DAO.UserDAO;
import com.LeaveGrievanceSystem.Model.Grievance;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/grievance")
public class grievanceservlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

		HttpSession session = request.getSession(false);

		int userId = (Integer) session.getAttribute("userId");

		Grievance grievance = new Grievance();

		grievance.setUserId(userId);

		grievance.setSubject(request.getParameter("subject"));

		grievance.setDescription(request.getParameter("description"));

		grievance.setStatus("Pending");

		UserDAO dao = new UserDAO();

		dao.raiseGrievance(grievance);

		response.sendRedirect("grievanceHistory");
	}
}