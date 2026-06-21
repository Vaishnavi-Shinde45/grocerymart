package com.grocerymart.dao.impl;

import com.grocerymart.dao.OrderDAO;
import com.grocerymart.model.Order;
import com.grocerymart.util.DBConnection;
import com.grocerymart.model.OrderItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public int placeOrder(Order order) {
        int orderId = 0;

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO orders(user_id, total_amount, status, address, order_date) VALUES (?, ?, ?, ?, NOW())";

            PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, order.getUserId());
            ps.setDouble(2, order.getTotalAmount());
            ps.setString(3, order.getStatus());
            ps.setString(4, order.getAddress());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    orderId = rs.getInt(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderId;
    }

    @Override
    public List<Order> getOrdersByUserId(int userId) {
        List<Order> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM orders WHERE user_id=? ORDER BY order_date DESC";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setAddress(rs.getString("address"));
                order.setOrderDate(rs.getTimestamp("order_date"));

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    

    @Override
    public Order getOrderById(int orderId) {
        Order order = null;

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM orders WHERE order_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setAddress(rs.getString("address"));
                order.setOrderDate(rs.getTimestamp("order_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return order;
    }

    @Override
    public boolean updateOrderStatus(int orderId, String status) {
        boolean result = false;

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE orders SET status=? WHERE order_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, status);
            ps.setInt(2, orderId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                result = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
    public List<OrderItem> getItemsByOrderId(int orderId) {

        List<OrderItem> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT oi.quantity, p.name, p.price, p.image_url " +
                           "FROM order_items oi " +
                           "JOIN products p ON oi.product_id = p.product_id " +
                           "WHERE oi.order_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                OrderItem item = new OrderItem();

                item.setProductName(rs.getString("name"));
                item.setPrice(rs.getDouble("price"));
                item.setQuantity(rs.getInt("quantity"));
                item.setImageUrl(rs.getString("image_url"));
                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}