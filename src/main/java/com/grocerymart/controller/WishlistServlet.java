package com.grocerymart.controller;

import java.io.IOException;
import java.util.List;

import com.grocerymart.dao.impl.WishlistDAOImpl;
import com.grocerymart.model.Product;
import com.grocerymart.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/wishlist")
public class WishlistServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        WishlistDAOImpl dao = new WishlistDAOImpl();
        List<Product> list = dao.getWishlistByUser(user.getUserId());

        request.setAttribute("wishlist", list);

        request.getRequestDispatcher("WEB-INF/views/wishlist.jsp")
               .forward(request, response);
    }
}