package ir.intellij.servlet.other;

import ir.intellij.model.Movie;
import ir.intellij.model.User;
import ir.intellij.service.MovieService;
import ir.intellij.service.UserService;
import ir.intellij.service.WatchListService;
import ir.intellij.service.impl.MovieServiceImpl;
import ir.intellij.service.impl.UserServiceImpl;
import ir.intellij.service.impl.WatchListServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class DeleteMovieServlet extends HttpServlet {
    MovieService movieService = new MovieServiceImpl();
    WatchListService watchListService = new WatchListServiceImpl();
    UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String userIdParam = req.getParameter("user_id");
        String movieIdParam = req.getParameter("movie_id");

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        if (userIdParam == null && movieIdParam == null ) {
            out.println("<h2 style='color:red> user and movie are required</h2>");
            return;
        }
        try{
            Long userId = Long.parseLong(userIdParam);
            Long movieId = Long.parseLong(movieIdParam);

            User user = userService.findById(userId);
            Movie movie = movieService.findById(movieId);

            if (user == null || movie == null) {
                out.println("<h3 style='color:orange'>User or Movie not found!</h3>");
                return;
            }

            watchListService.removeFromWatchList(user,movie);

            out.println("<h3 style='color:green'>Movie '" + movie.getTitle()
                    + "' removed from " + user.getUsername() + "'s watchlist successfully.</h3>");
            out.println("<a href='" + req.getContextPath() + "/user/watchlist.jsp'>Back to Watchlist</a>");

        }catch (Exception e){
            e.printStackTrace(out);
        }

    }
}
