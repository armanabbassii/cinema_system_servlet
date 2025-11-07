package ir.intellij.servlet;

import ir.intellij.model.Movie;
import ir.intellij.model.User;
import ir.intellij.service.MovieService;
import ir.intellij.service.RatingService;
import ir.intellij.service.impl.MovieServiceImpl;
import ir.intellij.service.impl.RatingServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/admin/allMovies")
public class MovieLibraryServlet extends HttpServlet {
private final MovieService movieService = new MovieServiceImpl();
    RatingService ratingService = new RatingServiceImpl();



    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        List<Movie> movies = movieService.movieList();
        Map<Long, Double> avgRatings = new HashMap<>();
        for (Movie m : movies) {
            avgRatings.put(m.getMovieId(), ratingService.calculateAverageRating(m.getMovieId()));
        }


        req.setAttribute("user", user);
        req.setAttribute("movies", movies);
        req.setAttribute("avgRatings", avgRatings);

        req.getRequestDispatcher("/views/movieLibrary.jsp").forward(req, resp);
    }

}
