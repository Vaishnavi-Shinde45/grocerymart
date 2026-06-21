package com.grocerymart.controller;

import java.io.IOException;

import com.grocerymart.dao.impl.CartDAOImpl;
import com.grocerymart.dao.impl.WishlistDAOImpl;
import com.grocerymart.model.Cart;
import com.grocerymart.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/move-to-cart")
public class MoveToCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        int productId = Integer.parseInt(request.getParameter("productId"));

        // ✅ Add to cart
        CartDAOImpl cartDao = new CartDAOImpl();
        cartDao.addToCart(new Cart(user.getUserId(), productId, 1));

        // ✅ Remove from wishlist
        WishlistDAOImpl wishDao = new WishlistDAOImpl();
        wishDao.removeFromWishlist(user.getUserId(), productId);

        response.sendRedirect("wishlist");
    }
}