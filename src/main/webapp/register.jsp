<%--
  Created by IntelliJ IDEA.
  User: abdol
  Date: 10/26/2025
  Time: 7:06 AM
  To change this template use File | Settings | File Templates.
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false"  %>
<html>
<head>
    <title>Register</title>

    <link rel="stylesheet" href="/Arman_Abbasi_HW19_133v2_war/css/register.css">
</head>
<body>

<form action="register" method="post">
    <h2>Register Form</h2>

    <div class="section">
        <label>Username:</label>
        <input type="text" name="username" required>
    </div>

    <div class="section">
        <label>Email:</label>
        <input type="email" name="email" required>
    </div>

    <div class="section">
        <label>Password:</label>
        <input type="password" name="password" required>
    </div>

    <div class="section">
        <button type="submit" class="submit-btn">Register</button>
    </div>

    <div class="section login-link">
        <p>If you already have an account, please
            <a href="${pageContext.request.contextPath}/views/login.jsp" class="login-btn">login</a>.
        </p>
    </div>

</form>

</body>
</html>