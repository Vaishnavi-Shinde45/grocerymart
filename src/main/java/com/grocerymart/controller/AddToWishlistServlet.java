package com.grocerymart.controller;

import java.io.IOException;

import com.grocerymart.dao.impl.WishlistDAOImpl;
import com.grocerymart.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/add-to-wishlist")
public class AddToWishlistServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        int productId = Integer.parseInt(request.getParameter("productId"));

        WishlistDAOImpl dao = new WishlistDAOImpl();
        dao.addToWishlist(user.getUserId(), productId);

        response.sendRedirect("home");
    }
}