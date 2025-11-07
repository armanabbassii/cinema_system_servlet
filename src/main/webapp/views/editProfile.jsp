<%@ page import="ir.intellij.model.User" %><%--
  Created by IntelliJ IDEA.
  User: dotin
  Date: 11/4/25
  Time: 12:18 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <title>edit Profile</title>
    <link rel="stylesheet" href="/Arman_Abbasi_HW19_133v2_war/css/editProfile.css">
    <link rel="stylesheet" href="/Arman_Abbasi_HW19_133v2_war/css/movieLibrary.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/bootstrap.min.css">

</head>
<body>
<% User user = (User) session.getAttribute("user");%>

<div class="container">

    <h2>Edit Profile</h2>

    <form action="${pageContext.request.contextPath}/admin/editProfile" method="post" enctype="multipart/form-data">
                <div class="profile-preview">
                    <% if (user != null && user.getProfileUrl() != null) { %>
                    <img src="data:image/png;base64,<%= user.getProfilePictureBase64() %>" alt="Profile Picture">
                    <% } else { %>
                    <img src="${pageContext.request.contextPath}/picture.jpg" alt="Profile">
                    <% } %></div>

        <label>Username</label>
        <input type="text" name="username" value="<%= user.getUsername() %>" required>

        <label>Email</label>
        <input type="email" name="email" value="<%= user.getEmail() %>" required>


        <label for="oldPassword">Old Password</label>
        <input type="password" name="oldPassword">

        <label for="newPassword">New Password</label>
        <input type="password" name="newPassword">

        <label for="confirmPassword">Confirm New Password</label>
        <input type="password" name="confirmPassword">

        <label>Profile Image</label>
        <input type="file" name="profileImage" accept="image/*">

        <button type="submit" class="btn">Save Changes</button>
        <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-secondary">Cancel</a>
    </form>

</div>

</body>
</html>
