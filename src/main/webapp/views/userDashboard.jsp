<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <title>UserDashboard</title>
    <link rel="stylesheet" href="/Arman_Abbasi_HW19_133v2_war/css/panel.css">
</head>
<body>

<section class="container">
    <div class="navigation">
        <h2>Welcome to User Dashboard</h2>
        <div class="links-grid">
            <div class="link-card">
                <a href="${pageContext.request.contextPath}/movie-admin"> All Movies</a>
            </div>
            <div class="link-card">
                <a href="${pageContext.request.contextPath}/editProfile"> Edit Movies</a>
            </div>
            <div class="link-card logout">
                <a href="${pageContext.request.contextPath}/logout"> Logout</a>
            </div>
        </div>
    </div>
</section>
</body>
</html>
