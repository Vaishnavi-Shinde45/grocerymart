<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.grocerymart.model.Order"%>

<%@ include file="/WEB-INF/partials/header.jsp" %>

<div class="order-container">

    <h2>📦 My Orders</h2>

    <%
    List<Order> orderList = (List<Order>) request.getAttribute("orderList");

    if (orderList != null && !orderList.isEmpty()) {
        for (Order o : orderList) {
    %>

    <div class="order-card">

        <!-- 🔝 HEADER -->
        <div class="order-header">
            <span>Order ID: <b><%= o.getOrderId() %></b></span>
            <span class="status">✔ Placed</span>
        </div>

        <!-- 📦 BODY -->
        <div class="order-body">
            <p><b>Total:</b> ₹<%= o.getTotalAmount() %></p>
            <p><b>Date:</b> <%= o.getOrderDate() %></p>
        </div>

        <!-- 🔗 ACTION -->
        <div class="order-footer">
            <a href="order-details?id=<%= o.getOrderId() %>" class="view-btn">View Details</a>
        </div>

    </div>

    <%
        }
    } else {
    %>

    <p class="empty-msg">No orders yet</p>

    <%
    }
    %>

</div>

<%@ include file="/WEB-INF/partials/footer.jsp" %>