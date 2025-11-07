package ir.intellij.servlet.filter;

import ir.intellij.model.Role;
import ir.intellij.model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebFilter ("/admin/*")
public class AdminFilterServlet implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);
        // if user dont login
        // اگر سشنش خالی بود، برش گردون به لاگین
        if(session == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        // شرط دوم،  اگه یوزر ادمین نبود، خطا بده
        User user = ((User) session.getAttribute("user"));
        if(user == null || !user.getRole().equals(Role.ADMIN)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "access denied");
        }
        chain.doFilter(request,response);





//        HttpServletRequest req = (HttpServletRequest) request;
//        HttpServletResponse resp = (HttpServletResponse) response;
//        HttpSession session = req.getSession(false);
//
//        User user = (session != null) ? (User) session.getAttribute("user") : null;
//
//        if(user != null && user.getRole() == Role.ADMIN){
//            chain.doFilter(request,response);
//        }else{
//            resp.setContentType("text/html");
//            PrintWriter writer = resp.getWriter();
//            writer.println("<html><body>");
//            writer.println("<h3>access denied,you don't have permission</3>");
//            writer.println("<a href='/Arman_Abbasi_HW19_133v2_war/login'>Back to login</a>");
//            writer.println("</body></html>");
        }
    }
