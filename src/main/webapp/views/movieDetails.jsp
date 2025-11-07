<%--
  Created by IntelliJ IDEA.
  User: dotin
  Date: 11/6/25
  Time: 9:09 AM
  To change this template use File | Settings | File Templates.
--%>
<%--<%@ page import="ir.intellij.model.Movie, ir.intellij.model.Comment" %>--%>
<%--<%@ page import="java.util.List" %>--%>
<%--<%@ page contentType="text/html;charset=UTF-8" language="java" %>--%>
<%--<html>--%>
<%--<head>--%>
<%--    <title>Movie Details</title>--%>
<%--    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/movieDetail.css">--%>
<%--    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/bootstrap.min.css">--%>
<%--</head>--%>
<%--<body class="container mt-5">--%>

<%--<%--%>
<%--    Movie movie = (Movie) request.getAttribute("movie");--%>
<%--    Double avgRating = (Double) request.getAttribute("avgRating");--%>
<%--    List<Comment> comments = (List<Comment>) request.getAttribute("comments");--%>
<%--%>--%>

<%--<h2><%= movie.getTitle() %></h2>--%>

<%--<div class="row mb-4">--%>
<%--    <div class="col-md-4">--%>
<%--        <%--%>
<%--            String base64Image = movie.getProfilePictureBase64();--%>
<%--            if (base64Image != null) {--%>
<%--        %>--%>
<%--        <img src="data:image/jpeg;base64,<%= base64Image %>" alt="<%= movie.getTitle() %>" class="img-fluid">--%>
<%--        <%--%>
<%--        } else {--%>
<%--        %>--%>
<%--        <img src="${pageContext.request.contextPath}/picture.jpg" alt="No poster" class="img-fluid">--%>
<%--        <%--%>
<%--            }--%>
<%--        %>--%>
<%--    </div>--%>
<%--    <div class="col-md-8">--%>
<%--        <p><strong>Genre:</strong> <%= movie.getGenre() %></p>--%>
<%--        <p><strong>Duration:</strong> <%= movie.getDuration() %> minutes</p>--%>
<%--        <p><strong>Release Date:</strong> <%= movie.getReleaseDate() %></p>--%>
<%--        <p><strong>Average Rating:</strong> <%= String.format("%.1f", avgRating) %> / 5</p>--%>
<%--    </div>--%>
<%--</div>--%>

<%--<hr>--%>

<%--<h3>Comments</h3>--%>
<%--<div class="mb-4">--%>
<%--    <%--%>
<%--        if (comments != null ) {--%>
<%--            for (Comment c : comments) {--%>
<%--    %>--%>
<%--    <div class="card mb-2">--%>
<%--        <div class="card-body">--%>
<%--            <p><strong><%= c.getUser().getUsername() %></strong> said:</p>--%>
<%--            <p><%= c.getText() %></p>--%>
<%--            <p class="text-muted"><small>Posted at: <%= c.getCreateAt() %></small></p>--%>
<%--        </div>--%>
<%--    </div>--%>
<%--    <%--%>
<%--        }--%>
<%--    } else {--%>
<%--    %>--%>
<%--    <p>No comments yet.</p>--%>
<%--    <%--%>
<%--        }--%>
<%--    %>--%>
<%--</div>--%>

<%--<hr>--%>

<%--<h3>Leave a Comment & Rate</h3>--%>
<%--<form action="${pageContext.request.contextPath}/movie/addComment" method="post">--%>
<%--    <input type="hidden" name="movieId" value="<%= movie.getMovieId() %>">--%>
<%--    <div class="mb-3">--%>
<%--        <label for="ratingValue" class="form-label">Your Rating (1 to 5):</label>--%>
<%--        <select id="ratingValue" name="ratingValue" class="form-select" required>--%>
<%--            <option value="">Select</option>--%>
<%--            <option value="1">1</option>--%>
<%--            <option value="2">2</option>--%>
<%--            <option value="3">3</option>--%>
<%--            <option value="4">4</option>--%>
<%--            <option value="5">5</option>--%>
<%--        </select>--%>
<%--    </div>--%>
<%--    <div class="mb-3">--%>
<%--        <label for="commentText" class="form-label">Comment:</label>--%>
<%--        <textarea id="commentText" name="text" class="form-control" rows="4" required></textarea>--%>
<%--    </div>--%>
<%--    <button type="submit" class="btn btn-primary">Submit</button>--%>
<%--</form>--%>

<%--<br>--%>
<%--<a href="${pageContext.request.contextPath}/admin/allMovies" class="btn btn-secondary">Back to Movie Library</a>--%>

<%--</body>--%>
<%--</html>--%>

<%@ page import="ir.intellij.model.Movie, ir.intellij.model.Comment" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Movie Details</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/movieDetail.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/bootstrap.min.css">
</head>
<body class="container mt-5">

<%
    Movie movie = (Movie) request.getAttribute("movie");
    Double avgRating = (Double) request.getAttribute("avgRating");
    java.util.List<Comment> comments = (java.util.List<Comment>) request.getAttribute("comments");
%>

<h2><%= movie.getTitle() %>
</h2>

<div class="movie-detail-container">
    <div class="movie-detail-header">
        <c:choose>
            <c:when test="${not empty movie.moviePicture}">
                <div class="text-center mb-3">
                    <img src="data:image/jpeg;base64,${movie.profilePictureBase64}"
                         alt="${movie.title}"
                         class="img-fluid mx-auto d-block small-image">
                </div>
            </c:when>
            <c:otherwise>
                <div class="text-center mb-3">
                    <img src="${pageContext.request.contextPath}/picture.jpg"
                         alt="${movie.title}"
                         class="img-fluid mx-auto d-block small-image">
                </div>
            </c:otherwise>
        </c:choose>
        <div class="info">
            <p><strong>Genre:</strong> <%= movie.getGenre() %></p>
            <p><strong>Duration:</strong> <%= movie.getDuration() %> minutes</p>
            <p><strong>Release Date:</strong> <%= movie.getReleaseDate() %></p>
            <p class="avg-rating"><strong>Average Rating:</strong> <%= String.format("%.1f", avgRating) %> / 5</p>
        </div>
    </div>

    <hr>

    <div class="comments-section">
        <h3>Comments</h3>
        <c:if test="${empty comments}">
            <p>No comments yet.</p>
        </c:if>
        <c:forEach var="c" items="${comments}">
            <div class="comment-card mb-2">
                <p><strong>${c.user.username}</strong> said:</p>
                <p>${c.text}</p>
                <p class="meta"><small>Posted at: ${c.createAt}</small></p>
            </div>
        </c:forEach>
    </div>

    <hr>

    <div class="comment-form">
        <h3>Leave a Comment & Rate</h3>
        <form action="${pageContext.request.contextPath}/admin/addComment" method="post">
            <input type="hidden" name="movieId" value="<%= movie.getMovieId() %>">

<%--                    <input type="hidden" name="movieId" value="<%= movie.getMovieId() %>">--%>
<%--            <input type="hidden" name="movieId" value="<%= movie.getMovieId() %>">--%>

            <div class="mb-3">
                <label for="ratingValue" class="form-label">Your Rating (1-5):</label>
                <select id="ratingValue" name="ratingValue" class="form-select" required>
                    <option value="">Select</option>
                    <option value="1">1</option>
                    <option value="2">2</option>
                    <option value="3">3</option>
                    <option value="4">4</option>
                    <option value="5">5</option>
                </select>
            </div>
            <div class="mb-3">
                <label for="commentText" class="form-label">Comment:</label>
                <textarea id="commentText" name="text" class="form-control" rows="4" required></textarea>
            </div>
            <button type="submit" class="btn btn-primary w-100">Submit</button>
        </form>
    </div>

    <div class="back-button">
        <a href="${pageContext.request.contextPath}/admin/allMovies" class="btn btn-secondary">Back to Library</a>
    </div>
</div>

</body>
</html>
