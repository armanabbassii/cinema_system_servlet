package ir.intellij.servlet.other;


import ir.intellij.model.Movie;
import ir.intellij.service.MovieService;
import ir.intellij.service.impl.MovieServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;

public class MovieServlet extends HttpServlet {
    private final MovieService movieService = new MovieServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String title = req.getParameter("title");
            String genre = req.getParameter("genre");
            Double duration = Double.parseDouble(req.getParameter("duration"));
            String releaseDate = req.getParameter("releaseDate");
            int rating = Integer.parseInt(req.getParameter("rating"));
            Movie movie = Movie.builder()
                    .title(title)
                    .genre(genre)
                    .duration(duration)
                    .releaseDate(LocalDate.parse(releaseDate))
                    .rating(rating)
                    .build();
            movieService.createMovie(movie);
            resp.sendRedirect(req.getContextPath() + "/admin/movies");

            resp.setContentType("text/html;charset=UTF-8");
            PrintWriter writer = resp.getWriter();
            writer.println("<h3>Movie added successfully!</h3>");
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error: " + e.getMessage());
        }
    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/pages/movies.html").forward(req, resp);

    }
}