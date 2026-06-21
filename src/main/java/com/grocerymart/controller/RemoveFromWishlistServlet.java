package com.grocerymart.controller;

import java.io.IOException;

import com.grocerymart.dao.impl.WishlistDAOImpl;
import com.grocerymart.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/remove-from-wishlist")
public class RemoveFromWishlistServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        int productId = Integer.parseInt(request.getParameter("productId"));

        WishlistDAOImpl dao = new WishlistDAOImpl();
        dao.removeFromWishlist(user.getUserId(), productId);

        response.sendRedirect("wishlist");
    }
}