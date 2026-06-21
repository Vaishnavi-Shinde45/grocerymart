package com.grocerymart.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.grocerymart.dao.impl.CartDAOImpl;
import com.grocerymart.model.Cart;
import com.grocerymart.model.User;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login-page");
            return;
        }

        CartDAOImpl dao = new CartDAOImpl();
        List<Cart> cartList = dao.getCartByUserId(user.getUserId());

        double total = 0;
        for (Cart c : cartList) {
            total += c.getPrice() * c.getQuantity();
        }

        request.setAttribute("cartList", cartList);
        request.setAttribute("total", total);

        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp")
               .forward(request, response);
    }
}