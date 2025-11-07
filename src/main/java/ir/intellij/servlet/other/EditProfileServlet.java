package ir.intellij.servlet.other;

import ir.intellij.model.User;
import ir.intellij.service.UserService;
import ir.intellij.service.impl.UserServiceImpl;
import ir.intellij.util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

@MultipartConfig(
        maxFileSize = 1024 * 1024 * 5,
        maxRequestSize = 1024 * 1024 * 10,
        fileSizeThreshold = 1024 * 1024
)
public class EditProfileServlet extends HttpServlet {

    UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute("user");
        req.setAttribute("user", user);

        req.getRequestDispatcher("edit-profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        Part usernamePart = req.getPart("username");
        Part emailPart = req.getPart("email");
        Part currentPasswordPart = req.getPart("currentPassword");
        Part newPasswordPart = req.getPart("newPassword");
        Part confirmPasswordPart = req.getPart("confirmPassword");
        Part profilePicturePart = req.getPart("pictureUrl");


        String username = new String(usernamePart.getInputStream().readAllBytes(), "UTF-8");
        String email = new String(emailPart.getInputStream().readAllBytes(), "UTF-8");
        String currentPassword = new String(currentPasswordPart.getInputStream().readAllBytes(), "UTF-8");
        String newPassword = new String(newPasswordPart.getInputStream().readAllBytes(), "UTF-8");
        String confirmPassword = new String(confirmPasswordPart.getInputStream().readAllBytes(), "UTF-8");

        byte[] profilePicture = null;
        if (profilePicturePart != null && profilePicturePart.getSize() > 0) {
            profilePicture = profilePicturePart.getInputStream().readAllBytes();
        }

        if (!username.isEmpty() && !username.equals(user.getUsername())) {
            user.setUsername(username);
        }
        if (!email.isEmpty() && !email.equals(user.getEmail())) {
            user.setEmail(email);
        }

        if (!Arrays.equals(profilePicture, user.getProfileUrl()) && profilePicture != null) {
            user.setProfileUrl(profilePicture);
        }

        if (!currentPassword.isEmpty() && !newPassword.isEmpty()) {

            if (!PasswordUtil.verify(currentPassword, user.getPassword())) {
                out.println("<h1 style='color: red'>Current password is incorrect!</h1>");
                return;
            }

            if (!newPassword.equals(confirmPassword)) {
                out.println("<h1 style='color: red'>New Password do not match!</h1>");
                return;
            }

            user.setPassword(PasswordUtil.encode(newPassword));
        }

        userService.update(user);

        session.setAttribute("user", user);
        resp.sendRedirect(req.getContextPath() + "/user");
    }
}

