package com.grocerymart.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.grocerymart.dao.impl.CartDAOImpl;
import com.grocerymart.model.Cart;
import com.grocerymart.model.User;

@WebServlet("/add-to-cart")
public class AddToCartServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login-page");
            return;
        }

        int userId = user.getUserId();
        int productId = Integer.parseInt(request.getParameter("productId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        Cart cart = new Cart(userId, productId, quantity);

        CartDAOImpl dao = new CartDAOImpl();
        dao.addToCart(cart);

        response.sendRedirect("view-cart");
    }
}