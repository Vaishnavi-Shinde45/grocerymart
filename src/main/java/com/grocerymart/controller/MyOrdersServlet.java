package com.grocerymart.controller;

import java.io.IOException;
import java.util.List;


import com.grocerymart.dao.impl.OrderDAOImpl;
import com.grocerymart.model.Order;
import com.grocerymart.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/my-orders")
public class MyOrdersServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login-page");
            return;
        }

        OrderDAOImpl dao = new OrderDAOImpl();
        List<Order> orderList = dao.getOrdersByUserId(user.getUserId());
        System.out.println("Logged User ID: " + user.getUserId());
        System.out.println("Orders count: " + orderList.size());
        request.setAttribute("orderList", orderList);

        request.getRequestDispatcher("/WEB-INF/views/my-orders.jsp")
               .forward(request, response);
    }
}