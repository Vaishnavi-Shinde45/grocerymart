<%@ page contentType="text/html; charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>GroceryMart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<div class="navbar">

    <div class="logo">🛒 GroceryMart</div>

    <!-- 🔍 SEARCH -->
    <form action="${pageContext.request.contextPath}/home" method="get" class="search-box">

        <input type="text" name="keyword" placeholder="Search products...">

        <!-- 🔥 KEEP CATEGORY -->
        <input type="hidden" name="category"
               value="<%= request.getAttribute("selectedCategory") != null ? request.getAttribute("selectedCategory") : "" %>">

        <button type="submit">Search</button>

    </form>

    <!-- 🔗 NAV LINKS -->
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/home">Home</a>
        <a href="${pageContext.request.contextPath}/view-cart">Cart</a>
        <a href="${pageContext.request.contextPath}/wishlist">Wishlist</a>
        <a href="${pageContext.request.contextPath}/my-orders">Orders</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>

</div>