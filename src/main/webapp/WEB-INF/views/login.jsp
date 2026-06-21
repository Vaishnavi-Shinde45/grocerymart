<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login - GroceryMart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/login.css">
</head>
<body>

<div class="container">
    <div class="form-box">
        <h2>Login</h2>
        
        <%
String success = request.getParameter("success");
String error = request.getParameter("error");

if ("true".equals(success)) {
%>
    <p style="color:green;">Login Successful!</p>
<%
} else if ("true".equals(error)) {
%>
    <p style="color:red;">Invalid Email or Password!</p>
<%
}
%>

        <form action="${pageContext.request.contextPath}/login" method="post">
            
            <input type="email" name="email" placeholder="Email" required>
            
            <input type="password" name="password" placeholder="Password" required>

            <button type="submit">Login</button>
        </form>

        <p>Don't have an account? 
            <a href="register-page">Register</a>
        </p>
    </div>
</div>

</body>
</html>