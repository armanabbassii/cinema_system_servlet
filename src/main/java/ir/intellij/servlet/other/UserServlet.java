package ir.intellij.servlet.other;


import ir.intellij.model.User;
import ir.intellij.service.UserService;
import ir.intellij.service.impl.UserServiceImpl;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

//@WebServlet("/users")
public class UserServlet extends HttpServlet {
    UserService userService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        userService = new UserServiceImpl();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            String email = req.getParameter("email");
            User user = User.builder().username(username).password(password).email(email).build();
            userService.save(user);

            resp.sendRedirect("/Arman_Abbasi_HW19_133v2_war/users"); //fixme : check the redirect

            resp.setContentType("text/html;charset=UTF-8");
            PrintWriter writer = resp.getWriter();
            writer.println("<h3>User registered successfully!</h3>");
            writer.close();
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "error" + e.getMessage());
        }
    }

        @Override
        protected void doGet (HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            resp.setContentType("text/html;charset=UTF-8");
            PrintWriter writer = resp.getWriter();

            writer.println("<!doctype html>");
            writer.println("<html lang='en'>");
            writer.println("<head>");
            writer.println("<meta charset='UTF-8'>");
            writer.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
            writer.println("<meta http-equiv='X-UA-Compatible' content='ie=edge'>");
            writer.println("<title>User</title>");
            writer.println("</head>");
            writer.println("<body>");
            writer.println("<h3>Register Form for NEW USERS</h3>");
            writer.println("<br>");
            writer.println("<form method='post'>");

            writer.println("<label for='username'>Username</label>");
            writer.println("<input type='text' name='username' placeholder='enter the username' required><br><br>");

            writer.println("<label for='password'>Password</label>");
            writer.println("<input type='password' name='password' placeholder='enter the password' required><br><br>");

            writer.println("<label for='email'>Email</label>");
            writer.println("<input type='text' name='email' placeholder='enter the email'><br><br>");

            writer.println("<input type='submit' value='Register'>");
            writer.println("<br>");
            writer.println("</form>");
            writer.println("</body>");
            writer.println("</html>");
            writer.close();
        }
    }
