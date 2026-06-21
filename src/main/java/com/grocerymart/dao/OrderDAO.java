package com.grocerymart.dao;

import java.util.List;
import com.grocerymart.model.Order;

public interface OrderDAO {

    int placeOrder(Order order); // returns generated order_id

    List<Order> getOrdersByUserId(int userId);

    Order getOrderById(int orderId);

    boolean updateOrderStatus(int orderId, String status);
}