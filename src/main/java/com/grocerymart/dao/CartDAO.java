package com.grocerymart.dao;

import java.util.List;
import com.grocerymart.model.Cart;

public interface CartDAO {

    boolean addToCart(Cart cart);

    List<Cart> getCartByUserId(int userId);
    
    boolean updateCart(int cartId, int quantity);

    boolean removeFromCart(int cartId);

    boolean clearCart(int userId);
}