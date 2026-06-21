<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.grocerymart.model.OrderItem"%>

<%@ include file="/WEB-INF/partials/header.jsp" %>

<div class="order-details-container">

    <h2>📦 Order Details</h2>

    <%
    List<OrderItem> items = (List<OrderItem>) request.getAttribute("orderItems");

    if (items != null && !items.isEmpty()) {
        double total = 0;

        for (OrderItem item : items) {
            double subtotal = item.getPrice() * item.getQuantity();
            total += subtotal;
    %>

    
<div class="order-item-card">
      
<img src="${pageContext.request.contextPath}/<%= item.getImageUrl() %>" class="item-img">
        <div class="item-info">
            <h3><%= item.getProductName() %></h3>
            <p>₹<%= item.getPrice() %></p>
            <p>Qty: <%= item.getQuantity() %></p>
        </div>

        <div class="item-total">
            ₹<%= subtotal %>
        </div>

    </div>

    <%
        }
    %>

    <div class="order-total">
        <h3>Total: ₹<%= total %></h3>
    </div>

    <%
    } else {
    %>

    <p class="empty-msg">No items found for this order</p>

    <%
    }
    %>

</div>

<%@ include file="/WEB-INF/partials/footer.jsp" %>