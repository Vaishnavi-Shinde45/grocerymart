<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.grocerymart.model.Cart"%>

<%@ include file="../partials/header.jsp" %>

<div class="container">

<h2>Checkout 🧾</h2>

<%
List<Cart> cartList = (List<Cart>) request.getAttribute("cartList");
double total = (double) request.getAttribute("total");
%>

<div class="checkout-container">

    <!-- LEFT SIDE (Items) -->
    <div class="checkout-left">

        <% for (Cart c : cartList) { %>
            <div class="checkout-item">
                <p><strong><%= c.getProductName() %></strong></p>
                <p>₹<%= c.getPrice() %> × <%= c.getQuantity() %></p>
                <p>₹<%= c.getPrice() * c.getQuantity() %></p>
            </div>
        <% } %>

    </div>

    <!-- RIGHT SIDE (Summary + Payment) -->
    <div class="checkout-right">

        <h3>Total Amount</h3>
        <div class="checkout-total">
            ₹<%= total %>
        </div>

        <form action="place-order" method="post">

            <!-- Address -->
            <label>Delivery Address:</label>
            <textarea name="address" required></textarea>

            <!-- Payment -->
            <h4>Select Payment Method</h4>

            <div class="payment-options">

                <label class="payment-box">
                    <input type="radio" name="payment" value="COD" checked>
                    Cash on Delivery
                </label>

                <label class="payment-box">
                    <input type="radio" name="payment" value="UPI" onclick="showUPI()">
                    UPI
                </label>

                <div id="upiBox" class="payment-details">
                    <input type="text" placeholder="Enter UPI ID">
                </div>

                <label class="payment-box">
                    <input type="radio" name="payment" value="CARD" onclick="showCard()">
                    Card
                </label>

                <div id="cardBox" class="payment-details">
                    <input type="text" placeholder="Card Number">
                    <input type="text" placeholder="Expiry">
                    <input type="text" placeholder="CVV">
                </div>

            </div>

            <button class="place-order-btn">Place Order</button>

        </form>

    </div>

</div>

</div>

<script>
function showUPI() {
    document.getElementById("upiBox").style.display = "block";
    document.getElementById("cardBox").style.display = "none";
}

function showCard() {
    document.getElementById("cardBox").style.display = "block";
    document.getElementById("upiBox").style.display = "none";
}
</script>

<%@ include file="../partials/footer.jsp" %>