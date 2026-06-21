<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Register - GroceryMart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/register.css">
</head>
<body>

<div class="container">
    <div class="form-box">
        <h2>Create Account</h2>
        <%
String success = request.getParameter("success");
String error = request.getParameter("error");

if ("true".equals(success)) {
%>
    <p style="color:green;">Registration Successful!</p>
<%
} else if ("true".equals(error)) {
%>
    <p style="color:red;">Registration Failed!</p>
<%
}
%>

        <form action="${pageContext.request.contextPath}/register" method="post">
            
            <input type="text" name="name" placeholder="Full Name" required>
            
            <input type="email" name="email" placeholder="Email" required>
            
            <input type="text" name="phone" placeholder="Phone Number" required>
            
            <input type="password" name="password" placeholder="Password" required>
            
            <textarea name="address" placeholder="Address" required></textarea>

            <button type="submit">Register</button>
        </form>

        <p>Already have an account? 
            <a href="login-page">Login</a>
        </p>
    </div>
</div>

</body>
</html>