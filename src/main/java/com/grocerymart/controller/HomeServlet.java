package com.grocerymart.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.grocerymart.dao.impl.ProductDAOImpl;
import com.grocerymart.model.Product;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ProductDAOImpl dao = new ProductDAOImpl();

        String category = request.getParameter("category");
        String keyword = request.getParameter("keyword");

        List<Product> products;

        // 🔥 CASE 1: Search present
        if (keyword != null && !keyword.trim().isEmpty()) {

            // 🔥 Search + Category
            if (category != null && !category.trim().isEmpty()) {
                products = dao.searchByCategory(keyword, category);
            } else {
                // 🔥 Only search
                products = dao.searchProducts(keyword);
            }

        } 
        // 🔥 CASE 2: No search
        else {

            if (category != null && !category.trim().isEmpty()) {
                products = dao.getProductsByCategory(category);
            } else {
                // 🔥 Default → all products
                products = dao.getAllProducts();
            }
        }

        request.setAttribute("productList", products);
        request.setAttribute("selectedCategory", category);

        request.getRequestDispatcher("WEB-INF/views/home.jsp").forward(request, response);
    }
}