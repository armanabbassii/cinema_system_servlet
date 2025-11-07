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
    <title>Login</title>
    <link rel="stylesheet" href="/Arman_Abbasi_HW19_133v2_war/css/register.css">
</head>
<body>

<form action="${pageContext.request.contextPath}/login" method="post">
    <h2>Login Form</h2>

    <div class="section">
        <label>Username:</label>
        <input type="text" name="username" required>
    </div>

    <div class="section">
        <label>Password:</label>
        <input type="password" name="password" required>
    </div>

    <div class="section">
        <button type="submit" class="submit-btn">Login</button>
    </div>

    <div class="section login-link">
        <p>If you don't register, please
            <a href="${pageContext.request.contextPath}/register.jsp" class="login-btn">register</a>.
        </p>
    </div>

</form>

</body>
</html>