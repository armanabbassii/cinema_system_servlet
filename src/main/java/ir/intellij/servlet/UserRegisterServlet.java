package ir.intellij.servlet;


import ir.intellij.model.Role;
import ir.intellij.model.User;
import ir.intellij.service.impl.UserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class UserRegisterServlet extends HttpServlet {
    private UserServiceImpl userService = new UserServiceImpl();

//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        req.getRequestDispatcher(req.getContextPath() + "index.jsp").forward(req, resp);
//    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
//        String role = req.getParameter("role");//fixme

        if (username == null || email == null || password == null) {
            req.setAttribute("error", "your registration is not complete!");
            req.getRequestDispatcher("/views/registerError.jsp").forward(req,resp);
            return;
        }

        Role userRole = Role.USER;
        User user = userService.register(username, email, password, userRole);
        resp.sendRedirect(req.getContextPath() + "/views/login.jsp");
//        req.getSession().setAttribute("successMessage", "Registration successful! Please login.");
//        PrintWriter writer = resp.getWriter();
//        resp.setContentType("text/html");
//        writer.println("<html><body>");
//        writer.println("<h2>User registered successfully!" + userRole + "</h2>");
//        writer.println("<a href='/Arman_Abbasi_HW19_133v2_war/login'>Go to login</a>");
//        writer.println("</body></html>");
    }
}
