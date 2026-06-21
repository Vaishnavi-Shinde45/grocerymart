package com.grocerymart.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.grocerymart.dao.impl.CartDAOImpl;
import com.grocerymart.model.Cart;
import com.grocerymart.model.User;

@WebServlet("/view-cart")
public class ViewCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
        	System.out.println("User is NULL");
            response.sendRedirect("login-page");
            return;
        }
        System.out.println("Logged User ID: " + user.getUserId());
        CartDAOImpl dao = new CartDAOImpl();
        
        List<Cart> cartList = dao.getCartByUserId(user.getUserId());

        request.setAttribute("cartList", cartList);

        request.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(request, response);
    }
}