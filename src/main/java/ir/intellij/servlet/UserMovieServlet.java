//package ir.intellij.servlet;
//
//
//import ir.intellij.model.Movie;
//import ir.intellij.service.UserService;
//import ir.intellij.service.impl.UserServiceImpl;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.util.List;
//
//public class UserMovieServlet extends HttpServlet {
//    UserService userService = new UserServiceImpl();
//
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        try {
//            Long userId = Long.parseLong(req.getParameter("userId"));
//            Long movieId = Long.parseLong(req.getParameter("movieId"));
//
//            userService.addMovieToUser(userId, movieId);
//
//            resp.sendRedirect("/servletProject_war/user-movies");
//
//            resp.setContentType("text/html;charset=UTF-8");
//            PrintWriter writer = resp.getWriter();
//            writer.println("<h3>Movie added successfully to User!</h3>");
//            writer.close();
//        } catch (Exception e) {
//            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "error" + e.getMessage());
//        }
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        resp.setContentType("text/html;charset=UTF-8");
//        PrintWriter writer = resp.getWriter();
//
//        writer.println("<!doctype html>");
//        writer.println("<html lang='en'>");
//        writer.println("<head>");
//        writer.println("<meta charset='UTF-8'>");
//        writer.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
//        writer.println("<meta http-equiv='X-UA-Compatible' content='ie=edge'>");
//        writer.println("<title>AddMovieToUser</title>");
//        writer.println("</head>");
//        writer.println("<body>");
//        writer.println("<h3>Add Movie To User</h3>");
//        writer.println("<br>");
//
//        writer.println("<form method='post'>");
//        writer.println("<label for='userId'>User Id</label>");
//        writer.println("<input type='text' name='userId' placeholder='enter the userId' ><br><br>");
//        writer.println("<label for='movieId'>Movie Id</label>");
//        writer.println("<input type='text' name='movieId' placeholder='enter the movieId' ><br><br>");
//        writer.println("<input type='submit' value='Add'>");
//        writer.println("<br>");
//        writer.println("<br>");
//        writer.println("</form>");
//
//        writer.println("<br><br>");
//
//        writer.println("<form method='get'>");
//        writer.println("<label for='userId'>User Id</label>");
//        writer.println("<input type='number' name='userId' placeholder='Enter the User Id' ><br><br>");
//        writer.println("<input type='submit' value='Watchlist'>");
//        writer.println("</form>");
//        writer.println("<br>");
////List
//        try {
//            String userIdStr = req.getParameter("userId");
//            Long userId = Long.parseLong(userIdStr);
//
//            List<Movie> watchlist = userService.listMoviesAddedToUser(userId);
//
//            if (watchlist.isEmpty()) {
//                writer.println("<p>No movies in the watchlist</p>");
//            } else {
//                writer.println("<table>");
//                writer.println("<tr>");
//                writer.println("<th>ID</th>");
//                writer.println("<th>Title</th>");
//                writer.println("<th>Genre</th>");
//                writer.println("<th>Duration (hours)</th>");
//                writer.println("</tr>");
//                for (Movie movie : watchlist) {
//                    writer.println("<tr>");
//                    writer.println("<td>" + movie.getMovieId() + "</td>");
//                    writer.println("<td>" + movie.getTitle() + "</td>");
//                    writer.println("<td>" + movie.getGenre() + "</td>");
//                    writer.println("<td>" + movie.getDuration() + "</td>");
//                    writer.println("</tr>");
//                }
//                writer.println("</table>");
//            }
//        } catch (Exception e) {
//            writer.println("<p>Error " + e.getMessage() + "</p>");
//        }
//        writer.println("</body>");
//        writer.println("</html>");
//        writer.close();
//    }
//}
