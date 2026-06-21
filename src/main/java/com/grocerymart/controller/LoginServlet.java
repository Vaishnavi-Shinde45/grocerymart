package com.grocerymart.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.grocerymart.dao.impl.UserDAOImpl;
import com.grocerymart.model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAOImpl dao = new UserDAOImpl();
        User user = dao.loginUser(email, password);

        if (user != null) {
        	System.out.println("User is NULL");
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            response.sendRedirect("home"); // next page (we will build)
        } else {
            response.sendRedirect("login-page?error=true\"");
        }
    }
}