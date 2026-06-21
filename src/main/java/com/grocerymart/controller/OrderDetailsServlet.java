package com.grocerymart.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.grocerymart.dao.impl.OrderDAOImpl;
import com.grocerymart.model.OrderItem;

@WebServlet("/order-details")
public class OrderDetailsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        // 🔥 Safety check (prevents 500 error)
        if (idParam == null || idParam.isEmpty()) {
            response.sendRedirect("my-orders");
            return;
        }

        int orderId = Integer.parseInt(idParam);

        OrderDAOImpl dao = new OrderDAOImpl();

        List<OrderItem> items = dao.getItemsByOrderId(orderId);

        // 🔥 DEBUG (optional)
        System.out.println("Order ID: " + orderId);
        System.out.println("Items count: " + items.size());

        request.setAttribute("orderItems", items);

        request.getRequestDispatcher("WEB-INF/views/order-details.jsp")
               .forward(request, response);
    }
}