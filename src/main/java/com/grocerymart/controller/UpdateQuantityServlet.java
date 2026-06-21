package com.grocerymart.controller;

import java.io.IOException;

import com.grocerymart.dao.impl.CartDAOImpl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/update-quantity")
public class UpdateQuantityServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int cartId = Integer.parseInt(request.getParameter("id"));
        String action = request.getParameter("action");

        CartDAOImpl dao = new CartDAOImpl();

        if ("increase".equals(action)) {
            dao.increaseQuantity(cartId);
        } else if ("decrease".equals(action)) {
            dao.decreaseQuantity(cartId);
        }

        response.sendRedirect("view-cart");
    }
}