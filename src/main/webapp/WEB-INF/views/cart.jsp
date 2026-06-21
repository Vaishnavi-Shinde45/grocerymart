<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.grocerymart.model.Cart" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Cart</title>

    <!-- LINK YOUR CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<h2 style="text-align:center;">🛒 My Cart</h2>

<%
double total = 0;
List<Cart> cartList = (List<Cart>) request.getAttribute("cartList");

if (cartList != null && !cartList.isEmpty()) {
%>

<div class="cart-container">

    <!-- LEFT SIDE -->
    <div class="cart-left">

    <%
        for (Cart c : cartList) {

            double itemTotal = c.getPrice() * c.getQuantity();
            total += itemTotal;
    %>

        <div class="cart-item">

            <!-- 🖼 IMAGE -->
            <img src="${pageContext.request.contextPath}/<%= c.getImageUrl() %>" alt="product">

            <!-- 📦 DETAILS -->
            <div class="item-details">
                <h3><%= c.getProductName() %></h3>
                <p>₹<%= c.getPrice() %></p>
            </div>

           <div class="quantity-box">
            <a href="update-quantity?id=<%= c.getCartId() %>&action=decrease">-</a>
              <span><%= c.getQuantity() %></span>
             <a href="update-quantity?id=<%= c.getCartId() %>&action=increase">+</a>
           </div>
           
            <!-- 💰 SUBTOTAL -->
            <div class="subtotal">
                ₹<%= itemTotal %>
            </div>

            <!-- ❌ REMOVE -->
            <div class="remove">
            <a href="remove-from-cart?id=<%= c.getCartId() %>" 
               onclick="return confirm('Remove this item from cart?')">🗑</a>
            </div>

        </div>

    <%
        }
    %>

    </div>

    <!-- RIGHT SIDE -->
    <div class="cart-right">

        <h3>Order Summary</h3>

        <div class="summary">
            <p>Subtotal <span>₹<%= total %></span></p>
            <p>Delivery <span>₹20</span></p>
            <hr>
            <h4>Total <span>₹<%= total + 20 %></span></h4>
        </div>

        <form action="place-order" method="post">
            <input type="hidden" name="totalAmount" value="<%= total %>">
            <button class="order-btn" type="submit">Place Order</button>
        </form>

    </div>

</div>

<%
} else {
%>

<p style="text-align:center;">Your cart is empty.</p>

<%
}
%>

</body>
</html>