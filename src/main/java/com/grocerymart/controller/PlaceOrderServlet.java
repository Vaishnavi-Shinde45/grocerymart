package com.grocerymart.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.grocerymart.dao.impl.CartDAOImpl;
import com.grocerymart.dao.impl.OrderDAOImpl;
import com.grocerymart.dao.impl.OrderItemDAOImpl;
import com.grocerymart.model.Cart;
import com.grocerymart.model.Order;
import com.grocerymart.model.OrderItem;
import com.grocerymart.model.User;

@WebServlet("/place-order")
public class PlaceOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login-page");
            return;
        }

        int userId = user.getUserId();
        String address = user.getAddress();
        double totalAmount = Double.parseDouble(request.getParameter("totalAmount"));

        CartDAOImpl cartDAO = new CartDAOImpl();
        List<Cart> cartList = cartDAO.getCartByUserId(userId);

        // 1️⃣ Insert into orders
        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setStatus("PLACED");
        order.setAddress(address);

        OrderDAOImpl orderDAO = new OrderDAOImpl();
        int orderId = orderDAO.placeOrder(order);

        // 2️⃣ Insert into order_items
        OrderItemDAOImpl itemDAO = new OrderItemDAOImpl();

        for (Cart c : cartList) {
            OrderItem item = new OrderItem();
            item.setOrderId(orderId);
            item.setProductId(c.getProductId());
            item.setQuantity(c.getQuantity());
            item.setPrice(c.getPrice());

            itemDAO.addOrderItem(item);
        }

        // 3️⃣ Clear cart
        cartDAO.clearCart(userId);

        // 4️⃣ Redirect
        response.sendRedirect("order-success");
    }
}