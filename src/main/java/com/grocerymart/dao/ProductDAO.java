package com.grocerymart.dao;

import java.util.List;
import com.grocerymart.model.Product;

public interface ProductDAO {

    List<Product> getAllProducts();

    List<Product> getProductsByCategory(String category);

    List<Product> searchProducts(String keyword);

    Product getProductById(int productId);

    boolean addProduct(Product product);

    boolean updateProduct(Product product);

    boolean deleteProduct(int productId);
}