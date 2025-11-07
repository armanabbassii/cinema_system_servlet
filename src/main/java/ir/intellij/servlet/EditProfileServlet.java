package ir.intellij.servlet;

import ir.intellij.model.User;
import ir.intellij.service.UserService;
import ir.intellij.service.impl.UserServiceImpl;
import ir.intellij.util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.Base64;

@WebServlet("/admin/editProfile")
@MultipartConfig
public class EditProfileServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/editProfile.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User currentUser = (User) session.getAttribute("user");

        if (currentUser == null) {
            resp.sendRedirect("/views/login.jsp");
            return;
        }

        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String oldPassword = req.getParameter("oldPassword");
        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");

        Part profilePart = req.getPart("profileImage");
        if (profilePart != null && profilePart.getSize() > 0) {
            byte[] imageBytes = profilePart.getInputStream().readAllBytes();
            currentUser.setProfileUrl(imageBytes);
        }

        currentUser.setUsername(username);
        currentUser.setEmail(email);

        if (oldPassword != null && !oldPassword.isEmpty() &&
                newPassword != null && !newPassword.isEmpty() &&
                confirmPassword != null && !confirmPassword.isEmpty()) {

            if (!PasswordUtil.verify(oldPassword, currentUser.getPassword())) {
                req.setAttribute("error", " Current password is incorrect.");
                req.getRequestDispatcher("/views/editProfile.jsp").forward(req, resp);
                return;
            }

            if (!newPassword.equals(confirmPassword)) {
                req.setAttribute("error", " New passwords do not match.");
                req.getRequestDispatcher("/views/editProfile.jsp").forward(req, resp);
                return;
            }

            currentUser.setPassword(PasswordUtil.encode(newPassword));
        }

        userService.update(currentUser);
        System.out.println("Updated user: " + currentUser.getUsername() + " | " + currentUser.getEmail());

        session.setAttribute("user", currentUser);
        req.setAttribute("message", " Profile updated successfully!");
        resp.sendRedirect(req.getContextPath() + "/admin/dashboard");
    }
}

