package com.grocerymart.dao.impl;

import com.grocerymart.dao.CartDAO;
import com.grocerymart.model.Cart;
import com.grocerymart.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CartDAOImpl implements CartDAO {

    @Override
    public boolean addToCart(Cart cart) {
        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO cart(user_id, product_id, quantity) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, cart.getUserId());
            ps.setInt(2, cart.getProductId());
            ps.setInt(3, cart.getQuantity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public List<Cart> getCartByUserId(int userId) {
        List<Cart> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT c.cart_id, c.product_id, c.quantity, " +
                    "p.name, p.price, p.image_url " +
                    "FROM cart c JOIN products p ON c.product_id = p.product_id " +
                    "WHERE c.user_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cart cart = new Cart();
                cart.setCartId(rs.getInt("cart_id"));
                cart.setProductId(rs.getInt("product_id"));
                cart.setQuantity(rs.getInt("quantity"));

                cart.setProductName(rs.getString("name"));
                cart.setPrice(rs.getDouble("price"));
                cart.setImageUrl(rs.getString("image_url"));
                //cart.setCategory(rs.getString("category"));

                list.add(cart);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean updateCart(int cartId, int quantity) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE cart SET quantity=? WHERE cart_id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, quantity);
            ps.setInt(2, cartId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
//    public boolean updateCart(int cartId, int quantity) {
//        boolean status = false;
//
//        try {
//            Connection con = DBConnection.getConnection();
//
//            String query = "UPDATE cart SET quantity=? WHERE cart_id=?";
//
//            PreparedStatement ps = con.prepareStatement(query);
//            ps.setInt(1, quantity);
//            ps.setInt(2, cartId);
//
//            int rows = ps.executeUpdate();
//
//            if (rows > 0) {
//                status = true;
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return status;
//    }

    @Override
    public boolean removeFromCart(int cartId) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM cart WHERE cart_id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, cartId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
//    public boolean removeFromCart(int cartId) {
//        boolean status = false;
//
//        try {
//            Connection con = DBConnection.getConnection();
//
//            String query = "DELETE FROM cart WHERE cart_id=?";
//
//            PreparedStatement ps = con.prepareStatement(query);
//            ps.setInt(1, cartId);
//
//            int rows = ps.executeUpdate();
//
//            if (rows > 0) {
//                status = true;
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//
//        return status;
//    }

    @Override
    public boolean clearCart(int userId) {
        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM cart WHERE user_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    public void increaseQuantity(int cartId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE cart SET quantity = quantity + 1 WHERE cart_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, cartId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void decreaseQuantity(int cartId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE cart SET quantity = quantity - 1 WHERE cart_id=? AND quantity > 1";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, cartId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
