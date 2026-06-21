package com.grocerymart.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.grocerymart.dao.impl.UserDAOImpl;
import com.grocerymart.model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 🔥 Get form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String address = request.getParameter("address");

        System.out.println("REGISTER HIT"); // ✅ Debug

        // 🔥 Create user object
        User user = new User(name, email, phone, password, address);

        UserDAOImpl dao = new UserDAOImpl();
        boolean status = dao.registerUser(user);

        if (status) {
            // ✅ Redirect to login (auth page)
            response.sendRedirect("auth?register=success");
        } else {
            // ❌ Error case
            response.sendRedirect("auth?register=error");
        }
    }
}