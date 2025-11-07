<%--
  Created by IntelliJ IDEA.
  User: dotin
  Date: 11/2/25
  Time: 10:31 PM
  To change this template use File | Settings | File Templates.
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <title>register</title>
    <link rel="stylesheet" href="./style/bootstrap.min.css">
</head>
<body class="bg-light d-flex justify-content-center align-items-center vh-100">
<div>
    <h3>Registration</h3>
    <form action= "${pageContext.request.contextPath}/front/registration" method="post" class="p-4 " style="width: 750px;">
        <div class="mb-3">
            <label for="username" class="form-label">Username</label>
            <input type="text" name="username" id="username" class="form-control" placeholder="Enter username">
        </div>
        <div class="mb-3">
            <label for="email" class="form-label">Email</label>
            <input type="text" name="email" id="email" class="form-control" placeholder="Enter username">
        </div>
        <div class="mb-3">
            <label for="password" class="form-label">Password</label>
            <input type="text" name="password" id="password" class="form-control" placeholder="Enter password">
        </div>
        <div class="d-flex justify-content-between mt-4">
            <input type="submit" value="Save" class="btn btn-primary w-45">
        </div>
    </form>
</div>
</body>
</html>