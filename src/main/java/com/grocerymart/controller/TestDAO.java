package com.grocerymart.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.grocerymart.dao.impl.ProductDAOImpl;
import com.grocerymart.dao.impl.CartDAOImpl;
import com.grocerymart.dao.impl.OrderDAOImpl;

import com.grocerymart.model.Product;
import com.grocerymart.model.Cart;
import com.grocerymart.model.Order;

@WebServlet("/test-dao")
public class TestDAO extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>DAO Testing</h2>");

        // 🔹 Test ProductDAO
        ProductDAOImpl productDAO = new ProductDAOImpl();
        List<Product> products = productDAO.getAllProducts();

        out.println("<h3>Products:</h3>");
        for (Product p : products) {
            out.println(p.getName() + " - ₹" + p.getPrice() + "<br>");
        }

        // 🔹 Test CartDAO
        CartDAOImpl cartDAO = new CartDAOImpl();
        List<Cart> cartList = cartDAO.getCartByUserId(1);

        out.println("<h3>Cart (User 1):</h3>");
        for (Cart c : cartList) {
            out.println("Product ID: " + c.getProductId() + " Qty: " + c.getQuantity() + "<br>");
        }

        // 🔹 Test OrderDAO
        OrderDAOImpl orderDAO = new OrderDAOImpl();
        List<Order> orders = orderDAO.getOrdersByUserId(1);

        out.println("<h3>Orders (User 1):</h3>");
        for (Order o : orders) {
            out.println("Order ID: " + o.getOrderId() + " Amount: ₹" + o.getTotalAmount() + "<br>");
        }
    }
}