package com.LeaveGrievanceSystem.Controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class logout extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);
        System.out.println(session);
        if (session != null) {
            session.invalidate();
        }
        System.out.println("logout session");
        System.out.println(session);

        response.sendRedirect(
            request.getContextPath() + "/login.jsp"
        );
    }
}