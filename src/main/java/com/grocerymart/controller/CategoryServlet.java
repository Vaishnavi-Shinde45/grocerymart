package com.grocerymart.controller;

import java.io.IOException;

import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.grocerymart.dao.impl.ProductDAOImpl;
import com.grocerymart.model.Product;

@WebServlet("/category")
public class CategoryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String category = request.getParameter("name");

        ProductDAOImpl dao = new ProductDAOImpl();
        List<Product> list = dao.getProductsByCategory(category);

        request.setAttribute("productList", list);

        request.getRequestDispatcher("/WEB-INF/views/home.jsp")
               .forward(request, response);
    }
}