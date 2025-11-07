<%--
  Created by IntelliJ IDEA.
  User: dotin
  Date: 11/7/25
  Time: 8:08 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <title>Comment Submitted</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/register.css">
</head>
<body>
<div class="container">
    <h2>✔ Your comment submitted successfully!</h2>
<%--    <a href="${pageContext.request.contextPath}/admin/movieDetails?id=${param.movieId}"--%>
<%--    <a href="${pageContext.request.contextPath}/admin/movieDetails?id=<%= movie.getMovieId()%>"></a>--%>

    <div class="footer">
        <a href="${pageContext.request.contextPath}/admin/allMovies">All Movies</a>
        <a href="${pageContext.request.contextPath}/admin/add-movies">Add Movie</a>
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</div>
</body>
</html>
