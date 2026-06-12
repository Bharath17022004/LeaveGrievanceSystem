
package com.LeaveGrievanceSystem.Controller;

import java.io.IOException;

import com.LeaveGrievanceSystem.DAO.UserDAO;
import com.LeaveGrievanceSystem.Model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class loginServlet extends HttpServlet {

	@Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        User user = dao.login(email, password);

        if (user != null) {

            HttpSession session = request.getSession();

            session.setAttribute("userId", user.getId());
            session.setAttribute("userName", user.getName());
            session.setAttribute("role", user.getRole());

            System.out.println("========== LOGIN SUCCESS ==========");
            System.out.println("User ID   : " + user.getId());
            System.out.println("User Name : " + user.getName());
            System.out.println("Role      : " + user.getRole());

            if ("Admin".equalsIgnoreCase(user.getRole())) {

                response.sendRedirect(
                        request.getContextPath() + "/adminservlet");

            } else {

                response.sendRedirect(
                        request.getContextPath() + "/dashboard");
            }

        } else {

            request.setAttribute(
                    "ERROR",
                    "Invalid Email or Password");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
        }
    }
}
