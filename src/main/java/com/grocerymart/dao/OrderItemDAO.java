package com.grocerymart.dao;

import java.util.List;
import com.grocerymart.model.OrderItem;

public interface OrderItemDAO {

    boolean addOrderItem(OrderItem item);

    List<OrderItem> getItemsByOrderId(int orderId);
}