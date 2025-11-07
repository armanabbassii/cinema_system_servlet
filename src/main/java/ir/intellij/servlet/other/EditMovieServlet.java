package ir.intellij.servlet.other;

import ir.intellij.model.Movie;
import ir.intellij.service.MovieService;
import ir.intellij.service.impl.MovieServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;

@MultipartConfig(
        maxFileSize = 1024 * 1024 * 5,
        maxRequestSize = 1024 * 1024 * 10,
        fileSizeThreshold = 1024 * 1024
)
public class EditMovieServlet extends HttpServlet {
    MovieService movieService = new MovieServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/editMovie.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        Part titlePart = req.getPart("title");
        Part releaseDatePart = req.getPart("releaseDate");
        Part genrePart = req.getPart("genre");
        Part ratingPart = req.getPart("rating");
        Part durationPart = req.getPart("duration");
        Part picturePart = req.getPart("pictureUrl");

        String title = new String(titlePart.getInputStream().readAllBytes(), "UTF-8");
        Movie movie = movieService.findByTitle(title);

        String releaseDate = new String(releaseDatePart.getInputStream().readAllBytes(), "UTF-8");
        String genre = new String(genrePart.getInputStream().readAllBytes(), "UTF-8");
        String rating = new String(ratingPart.getInputStream().readAllBytes(), "UTF-8");
        String duration = new String(durationPart.getInputStream().readAllBytes(), "UTF-8");


        byte[] moviePicture = null;
        if (picturePart != null && picturePart.getSize() > 0) {
            moviePicture = picturePart.getInputStream().readAllBytes();
        }

        if (movie != null) {
            if (!title.isEmpty()) {
            movie.setTitle(title);
            }
            if (!genre.isEmpty()) {
                movie.setGenre(genre);
            }
            if (!duration.isEmpty()) {
                movie.setDuration(Double.parseDouble(duration));
            }
            if (!releaseDate.isEmpty()) {
                movie.setReleaseDate(LocalDate.parse(releaseDate));
            }
            if (!rating.isEmpty()) {
                movie.setRating(Double.parseDouble(rating));
            }

            if (!Arrays.equals(moviePicture, movie.getMoviePicture())) {
                movie.setMoviePicture(moviePicture);
            }
        }

        movieService.updateMovie(movie);
        resp.sendRedirect(req.getContextPath() + "/admin");
    }
}
