<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.grocerymart.model.Product"%>

<%@ include file="/WEB-INF/partials/header.jsp" %>

<%
String selectedCategory = (String) request.getAttribute("selectedCategory");
List<Product> products = (List<Product>) request.getAttribute("productList");
%>

<!-- 🔥 CATEGORY ROW -->
<div class="category-row">

    <a href="home" class="category-item <%= (selectedCategory == null) ? "active" : "" %>">
        🏠 <p>All</p>
    </a>

    <a href="home?category=Fruits" class="category-item <%= "Fruits".equals(selectedCategory) ? "active" : "" %>">
        🍎 <p>Fruits</p>
    </a>

    <a href="home?category=Vegetables" class="category-item <%= "Vegetables".equals(selectedCategory) ? "active" : "" %>">
        🥕 <p>Vegetables</p>
    </a>

    <a href="home?category=Dairy" class="category-item <%= "Dairy".equals(selectedCategory) ? "active" : "" %>">
        🥛 <p>Dairy</p>
    </a>

    <a href="home?category=Grocery" class="category-item <%= "Grocery".equals(selectedCategory) ? "active" : "" %>">
        🍚 <p>Grocery</p>
    </a>

    <a href="home?category=Beverages" class="category-item <%= "Beverages".equals(selectedCategory) ? "active" : "" %>">
        🥤 <p>Beverages</p>
    </a>

</div>

<!-- 🛍️ PRODUCT SECTION -->
<div class="container">
    <div class="product-container">

        <%
        if (products != null && !products.isEmpty()) {
            for (Product p : products) {
        %>

        <div class="product-card">
        <div class="wishlist-icon">
        <form action="add-to-wishlist" method="post">
    <input type="hidden" name="productId" value="<%= p.getProductId() %>">
    <button type="submit" class="wishlist-btn">❤️</button>
</form>
</div>

    <!-- 🔥 Discount badge -->
    <span class="discount">20% OFF</span>

    <img src="${pageContext.request.contextPath}/<%= p.getImageUrl() %>" alt="product">

    <h3><%= p.getName() %></h3>

    <p class="category"><%= p.getCategory() %></p>

    <p class="price">₹<%= p.getPrice() %></p>

    <form action="add-to-cart" method="post">
        <input type="hidden" name="productId" value="<%= p.getProductId() %>">
        <input type="hidden" name="quantity" value="1">

        <button class="add-btn">Add to Cart</button>
    </form>

</div>

        <%
            }
        } else {
        %>

        <p>No products found</p>

        <%
        }
        %>

    </div>
</div>

<%@ include file="/WEB-INF/partials/footer.jsp" %>