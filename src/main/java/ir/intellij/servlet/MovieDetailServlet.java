package ir.intellij.servlet;

import ir.intellij.model.Comment;
import ir.intellij.model.Movie;
import ir.intellij.service.CommentService;
import ir.intellij.service.MovieService;
import ir.intellij.service.RatingService;
import ir.intellij.service.impl.CommentServiceImpl;
import ir.intellij.service.impl.MovieServiceImpl;
import ir.intellij.service.impl.RatingServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/movieDetails")
public class MovieDetailServlet extends HttpServlet {
    MovieService movieService = new MovieServiceImpl();
    CommentService commentService = new CommentServiceImpl();
    RatingService ratingService = new RatingServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String movieIdParams = req.getParameter("id");
        if (movieIdParams == null || movieIdParams.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/allMovies");
            return;
        }

        Long movieId = Long.valueOf(movieIdParams);

        Movie movie = movieService.findById(movieId);
        List<Comment> commentList = commentService.commentList(movieId);
        Double avgRating = ratingService.calculateAverageRating(movieId);

        req.setAttribute("movie", movie);
        req.setAttribute("comments", commentList);
        req.setAttribute("avgRating", avgRating);
        req.getRequestDispatcher("/views/movieDetails.jsp").forward(req, resp);
    }
}
