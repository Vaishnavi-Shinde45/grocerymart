package com.grocerymart.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.grocerymart.model.Product;
import com.grocerymart.util.DBConnection;

public class WishlistDAOImpl {

    // ✅ ADD TO WISHLIST
    public void addToWishlist(int userId, int productId) {
        try {
            Connection con = DBConnection.getConnection();

            // 🔥 Prevent duplicate entries
            String checkQuery = "SELECT * FROM wishlist WHERE user_id=? AND product_id=?";
            PreparedStatement checkPs = con.prepareStatement(checkQuery);
            checkPs.setInt(1, userId);
            checkPs.setInt(2, productId);

            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                String insertQuery = "INSERT INTO wishlist(user_id, product_id) VALUES (?,?)";
                PreparedStatement ps = con.prepareStatement(insertQuery);
                ps.setInt(1, userId);
                ps.setInt(2, productId);

                ps.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ GET WISHLIST ITEMS
    public List<Product> getWishlistByUser(int userId) {

        List<Product> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT p.product_id, p.name, p.price, p.image_url " +
                           "FROM wishlist w " +
                           "JOIN products p ON w.product_id = p.product_id " +
                           "WHERE w.user_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Product p = new Product();

                p.setProductId(rs.getInt("product_id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
                p.setImageUrl(rs.getString("image_url"));

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ✅ REMOVE FROM WISHLIST
    public void removeFromWishlist(int userId, int productId) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM wishlist WHERE user_id=? AND product_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ps.setInt(2, productId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}