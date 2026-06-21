<%@ page contentType="text/html; charset=UTF-8"%>

<%@ include file="/WEB-INF/partials/header.jsp" %>

<div class="success-container">

    <div class="success-card">

        <!-- ✅ ICON -->
        <div class="success-icon">✅</div>

        <!-- ✅ MESSAGE -->
        <h2>Order Placed Successfully!</h2>
        <p>Thank you for shopping with us 🎉</p>

        <!-- OPTIONAL ORDER ID -->
        <%
            Integer orderId = (Integer) request.getAttribute("orderId");
            if (orderId != null) {
        %>
            <p class="order-id">Order ID: <b><%= orderId %></b></p>
        <%
            }
        %>

        <!-- ✅ BUTTONS -->
        <div class="success-actions">
            <a href="home" class="btn-home">Continue Shopping</a>
            <a href="my-orders" class="btn-orders">View Orders</a>
        </div>

    </div>

</div>

<%@ include file="/WEB-INF/partials/footer.jsp" %>