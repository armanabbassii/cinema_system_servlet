package ir.intellij.servlet;

import ir.intellij.model.Movie;
import ir.intellij.service.MovieService;
import ir.intellij.service.impl.MovieServiceImpl;
import jakarta.persistence.Lob;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;

@MultipartConfig(
        maxFileSize =1024 * 1024 * 5,
        maxRequestSize = 1024 * 1024 * 10,
        fileSizeThreshold = 1024 * 1024
)

public class AddMovieServlet extends HttpServlet {
    MovieService movieService = new MovieServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/addMovie.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Part titlePart = req.getPart("title");
        Part genrePart = req.getPart("genre");
        Part durationPart = req.getPart("duration");
        Part releaseDatePart = req.getPart("releaseDate");
//        Part ratingPart = req.getPart("rating");
        Part picturePart = req.getPart("picturePart");

        String title = new String (titlePart.getInputStream().readAllBytes(), "UTF-8");

        String genre = new String(genrePart.getInputStream().readAllBytes(),"UTF-8");
        String duration = new String(durationPart.getInputStream().readAllBytes(),"UTF-8");
        String releaseDate = new String(releaseDatePart.getInputStream().readAllBytes(),"UTF-8");
//        String rating = new String(ratingPart.getInputStream().readAllBytes(),"UTF-8");


        byte[] moviePicture = null;
        if(picturePart !=null && picturePart.getSize() > 0){
            moviePicture = picturePart.getInputStream().readAllBytes();
        }

        Movie movie = Movie.builder()
                .title(title)
                .genre(genre)
//                .rating(Double.parseDouble(rating))
                .duration(Double.valueOf(duration))
                .releaseDate(LocalDate.parse(releaseDate))
                .moviePicture(moviePicture)
                .build();

        movieService.createMovie(movie);
        System.out.println("Movie picture: " + moviePicture);
        resp.sendRedirect(req.getContextPath() + "/admin/allMovies");

    }
}
