package ir.intellij.servlet;

import ir.intellij.model.Movie;
import ir.intellij.service.MovieService;
import ir.intellij.service.RatingService;
import ir.intellij.service.impl.MovieServiceImpl;
import ir.intellij.service.impl.RatingServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/search")
public class SearchMovieListServlet extends HttpServlet {
    private final MovieService movieService = new MovieServiceImpl();
    private final RatingService ratingService = new RatingServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doGet(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String query = req.getParameter("query");
        if (query == null || query.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/allMovies");
        }

        List<Movie> movieList = movieService.searchMovies(query);
        Map<Long, Double> avgRatings = new HashMap<>();
        for (Movie m : movieList) {
            avgRatings.put(m.getMovieId(), ratingService.calculateAverageRating(m.getMovieId()));
        }
        req.setAttribute("movies", movieList);
        req.setAttribute("avgRatings", avgRatings);
        req.setAttribute("searchQuery", query);
        req.getRequestDispatcher("/views/movieLibrary.jsp").forward(req, resp);
    }
}
