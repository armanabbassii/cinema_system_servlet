<%--<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>--%>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>--%>

<%--<html>--%>
<%--<head>--%>
<%--    <title>Movie Library</title>--%>
<%--    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/movieList.css">--%>
<%--    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/bootstrap.min.css">--%>

<%--</head>--%>
<%--<body class="bg-light">--%>

<%--<!-- Navbar -->--%>
<%--<nav class="navbar fixed-top shadow-sm">--%>
<%--    <div class="container d-flex justify-content-between align-items-center">--%>
<%--        <div class="d-flex align-items-center">--%>
<%--            <h4 class="mb-0 ms-2">Movie Library</h4>--%>
<%--        </div>--%>

<%--        <form class="d-flex" role="search" action="${pageContext.request.contextPath}/search" method="post">--%>
<%--            <input class="form-control me-2" type="search" name="search" placeholder="Search title">--%>
<%--            <button class="btn btn-warning" type="submit">Search</button>--%>
<%--        </form>--%>
<%--    </div>--%>
<%--</nav>--%>

<%--<!-- Content -->--%>
<%--<div class="container mt-5 pt-5">--%>
<%--    <div class="row g-4">--%>
<%--        <c:forEach var="movie" items="${movies}">--%>
<%--            <div class="col-md-4 col-lg-3">--%>
<%--                <div class="card shadow-sm border-0 h-100">--%>

<%--                    <!-- Poster -->--%>
<%--                    <c:choose>--%>
<%--                        <c:when test="${not empty movie.profilePictureBase64}">--%>
<%--                            <img src="data:image/jpeg;base64,${movie.profilePictureBase64}"--%>
<%--                                 alt="${movie.title}" class="card-img-top">--%>
<%--                        </c:when>--%>
<%--                        <c:otherwise>--%>
<%--                            <img src="${pageContext.request.contextPath}/images/no-poster.png"--%>
<%--                                 alt="No poster" class="card-img-top">--%>
<%--                        </c:otherwise>--%>
<%--                    </c:choose>--%>

<%--                    <!-- Movie Info -->--%>
<%--                    <div class="card-body">--%>
<%--                        <h6>${movie.title}</h6>--%>
<%--                        <p><strong>Genre:</strong> ${movie.genre}</p>--%>
<%--                        <p><strong>Rating:</strong> ${movie.rating}</p>--%>
<%--                        <p><strong>Release:</strong> ${movie.releaseDate}</p>--%>
<%--                    </div>--%>
<%--                </div>--%>
<%--            </div>--%>
<%--        </c:forEach>--%>
<%--    </div>--%>

<%--    <!-- Footer actions -->--%>
<%--    <div class="text-center mt-5">--%>
<%--        <a href="${pageContext.request.contextPath}/logout" class="btn btn-outline-danger">Logout</a>--%>
<%--        <a href="${pageContext.request.contextPath}/admin/add-movies" class="btn btn-warning">Add Movie</a>--%>
<%--        <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-primary">Dashboard</a>--%>
<%--    </div>--%>
<%--</div>--%>
<%--</body>--%>
<%--</html>--%>


<%@ page import="java.util.List" %>
<%@ page import="ir.intellij.model.Movie" %>
<%@ page import="java.util.Map" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/Arman_Abbasi_HW19_133v2_war/css/movieLibrary.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/bootstrap.min.css">
</head>
<body>
<!-- Navbar -->
<nav class="navbar fixed-top shadow-sm">
    <div class="container d-flex justify-content-between align-items-center">
        <div class="d-flex align-items-center">
            <h4 class="mb-0 ms-2">Movie Library</h4>
        </div>

        <form class="d-flex" role="search" action="${pageContext.request.contextPath}/search" method="post">
            <input class="form-control me-2" type="search" name="query" placeholder="Search title">
            <button class="btn btn-warning" type="submit">Search</button>
        </form>
    </div>
</nav>

<h2>🎬 Movie Library</h2>
<%
    String searchQuery = (String) request.getAttribute("searchQuery");
    if (searchQuery != null) {
%>
<p style="text-align:center; color:gray;">
    Showing results for: <strong><%= searchQuery %></strong>
</p>
<%
    }
%>
<%
    List<Movie> movies = (List<Movie>) request.getAttribute("movies");
    Map<Long,Double> avgRatings = (Map<Long,Double>) request.getAttribute("avgRatings");


    if (movies != null && !movies.isEmpty()) {
%>
<div class="movie-grid">
    <%
        for (Movie movie : movies) {
            Double avg = avgRatings.get(movie.getMovieId());

    %>
    <div class="movie-card">
        <%
            String base64Image = movie.getProfilePictureBase64();
            if (base64Image != null) {
        %>
        <img src="data:image/jpeg;base64,<%= base64Image %>" alt="<%= movie.getTitle() %>">
        <%
        } else {
        %>
        <img src="${pageContext.request.contextPath}/picture.jpg" alt="No poster">
        <%
            }
        %>

        <h3><%= movie.getTitle() %>
        </h3>
        <p><strong>Genre:</strong> <%= movie.getGenre() %>
        </p>
        <p><strong>Duration:</strong> <%= movie.getDuration() %> min</p>
<%--        <p><strong>Average Rating:</strong> <%= avgRatings.get(movie.getMovieId()) %></p>--%>
        <%
            if (avg != null) {
        %>
        <p><strong>Average Rating:</strong> <%= String.format("%.1f", avg) %> / 5</p>
        <%
        } else {
        %>
        <p><strong>Average Rating:</strong> No ratings yet</p>
        <%
            }
        %>
        </p>
        <p><strong>Release:</strong> <%= movie.getReleaseDate() %>
        </p>
        <a href="${pageContext.request.contextPath}/admin/movieDetails?id=<%= movie.getMovieId()%>" class="btn btn-warning w-100">Details</a>
    </div>
    <%
        }
    %>
</div>
<%
} else {
%>
<p style="text-align:center;">No movies found.</p>
<%
    }
%>

<div class="footer">
    <a href="${pageContext.request.contextPath}/admin/allMovies">All Movies</a>
    <a href="${pageContext.request.contextPath}/admin/add-movies">Add Movie</a>
    <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
    <a href="${pageContext.request.contextPath}/logout">Logout</a>
</div>

</body>
</html>