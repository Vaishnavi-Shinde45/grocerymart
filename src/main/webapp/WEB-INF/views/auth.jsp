<%@ page contentType="text/html; charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>GroceryMart - Login</title>

    <style>
        body {
            margin: 0;
            height: 100vh;
            font-family: Arial, sans-serif;
            background: linear-gradient(to right, #2e7d32, #66bb6a);
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .auth-container {
            width: 350px;
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.2);
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        input {
            width: 100%;
            padding: 10px;
            margin: 8px 0;
            border-radius: 6px;
            border: 1px solid #ccc;
        }

        button {
            width: 100%;
            padding: 10px;
            background: #2e7d32;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            margin-top: 10px;
        }

        button:hover {
            background: #1b5e20;
        }

        .toggle {
            text-align: center;
            margin-top: 12px;
            color: blue;
            cursor: pointer;
        }

        .form-box {
            display: none;
        }

        .active {
            display: block;
        }

        .msg {
            text-align: center;
            margin-bottom: 10px;
            font-size: 14px;
        }

        .success {
            color: green;
        }

        .error {
            color: red;
        }
    </style>
</head>

<body>

<div class="auth-container">

    <%
        String msg = request.getParameter("register");
    String logoutMsg = request.getParameter("logout");
    %>

    <!-- 🔐 LOGIN FORM -->
    <div id="loginForm" class="form-box active">
        <h2>Login</h2>

        <% if ("success".equals(msg)) { %>
    <p class="msg success">Registration Successful! Please login.</p>
<% } else if ("error".equals(msg)) { %>
    <p class="msg error">Registration Failed. Try again.</p>
<% } %>

<% if ("success".equals(logoutMsg)) { %>
    <p class="msg success">Logged out successfully!</p>
<% } %>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <input type="email" name="email" placeholder="Enter Email" required>
            <input type="password" name="password" placeholder="Enter Password" required>
            <button type="submit">Login</button>
        </form>

        <p class="toggle" onclick="showRegister()">
            Don't have an account? Register
        </p>
    </div>

    <!-- 📝 REGISTER FORM -->
    <div id="registerForm" class="form-box">
        <h2>Register</h2>

        <form action="${pageContext.request.contextPath}/register" method="post">
            <input type="text" name="name" placeholder="Enter Name" required>
            <input type="email" name="email" placeholder="Enter Email" required>
            <input type="text" name="phone" placeholder="Enter Phone" required>
            <input type="text" name="address" placeholder="Enter Address" required>
            <input type="password" name="password" placeholder="Enter Password" required>
            <button type="submit">Register</button>
        </form>

        <p class="toggle" onclick="showLogin()">
            Already have an account? Login
        </p>
    </div>

</div>

<script>
function showRegister() {
    document.getElementById("loginForm").classList.remove("active");
    document.getElementById("registerForm").classList.add("active");
}

function showLogin() {
    document.getElementById("registerForm").classList.remove("active");
    document.getElementById("loginForm").classList.add("active");
}

// 🔥 AUTO OPEN REGISTER
window.onload = function() {
    if (window.location.hash === "#register") {
        showRegister();
    }
}
</script>

</body>
</html>