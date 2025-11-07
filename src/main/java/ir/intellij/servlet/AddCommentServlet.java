package ir.intellij.servlet;

import ir.intellij.model.Comment;
import ir.intellij.model.Movie;
import ir.intellij.model.Rating;
import ir.intellij.model.User;
import ir.intellij.service.CommentService;
import ir.intellij.service.MovieService;
import ir.intellij.service.RatingService;
import ir.intellij.service.UserService;
import ir.intellij.service.impl.CommentServiceImpl;
import ir.intellij.service.impl.MovieServiceImpl;
import ir.intellij.service.impl.RatingServiceImpl;
import ir.intellij.service.impl.UserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

@WebServlet("/admin/addComment")
@MultipartConfig
public class AddCommentServlet extends HttpServlet {
    private CommentService commentService = new CommentServiceImpl();
    private RatingService ratingService = new RatingServiceImpl();
    private MovieService movieService = new MovieServiceImpl();
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String movieIdParam = req.getParameter("movieId");
        String ratingValueParam = req.getParameter("ratingValue");
        String text = req.getParameter("text");
        // فرض کنیم کاربر از سشن گرفته می‌شود:
        User user = (User) req.getSession().getAttribute("user");

        if (movieIdParam == null || movieIdParam.trim().isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/admin/allMovies");
            return;
        }
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
            return;
        }

        Long movieId = Long.valueOf(movieIdParam);
        Movie movie = movieService.findById(movieId);
        if (movie == null) {
            resp.sendRedirect(req.getContextPath() + "/admin/allMovies");
            return;
        }

        if (ratingValueParam != null && !ratingValueParam.trim().isEmpty()) {
            try {
                int ratingValue = Integer.parseInt(ratingValueParam);
                Rating rating = new Rating();
                rating.setMovie(movie);
                rating.setUser(user);
                rating.setRatingValue(ratingValue);
                ratingService.addRate(rating);
            } catch (NumberFormatException e) {
            }
        }

        if (text != null && !text.trim().isEmpty()) {
            Comment comment = new Comment();
            comment.setMovie(movie);
            comment.setUser(user);
            comment.setText(text);
            comment.setCreateAt(LocalDate.now());
            commentService.addComment(comment);
        }

//        resp.sendRedirect(req.getContextPath() + "/admin/addComment?id=" + movieId + "&success=1");
        req.getRequestDispatcher("/views/comment.jsp").forward(req, resp);

    }
}