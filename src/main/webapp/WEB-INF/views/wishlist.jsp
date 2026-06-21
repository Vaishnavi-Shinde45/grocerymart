<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.grocerymart.model.Product"%>

<%@ include file="/WEB-INF/partials/header.jsp" %>

<div class="container">

    <h2>❤️ My Wishlist</h2>

    <%
        List<Product> list = (List<Product>) request.getAttribute("wishlist");
        
        if (list != null && !list.isEmpty()) {
            for (Product p : list) {
    %>

    <div class="wishlist-card">

        <!-- 🖼 PRODUCT IMAGE -->
        <img src="${pageContext.request.contextPath}/<%= p.getImageUrl() %>" alt="product">

        <!-- 📦 DETAILS -->
        <h3><%= p.getName() %></h3>
        <p class="price">₹<%= p.getPrice() %></p>

        <!-- 🛒 MOVE TO CART -->
        <a href="${pageContext.request.contextPath}/move-to-cart?productId=<%= p.getProductId() %>" 
           class="move-btn">
           Move to Cart
        </a>

        <!-- ❌ REMOVE -->
        <a href="${pageContext.request.contextPath}/remove-from-wishlist?productId=<%= p.getProductId() %>" 
           class="remove-btn">
           Remove
        </a>

    </div>

    <%
            }
        } else {
    %>

        <!-- 😕 EMPTY STATE -->
        <p class="empty-msg">Your wishlist is empty ❤️</p>

    <%
        }
    %>

</div>

<%@ include file="/WEB-INF/partials/footer.jsp" %>