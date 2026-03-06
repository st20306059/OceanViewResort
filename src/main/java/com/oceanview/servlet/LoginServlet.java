package com.oceanview.servlet;

import com.oceanview.model.User;
import com.oceanview.service.AuthService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

    private AuthService authService;

    @Override
    public void init() {
        authService = new AuthService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("loggedInUser") != null) {
            resp.sendRedirect(req.getContextPath() + "/dashboard");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            User user = authService.authenticate(username, password);
            if (user != null) {
                HttpSession oldSession = req.getSession(false);
                if (oldSession != null) oldSession.invalidate();

                HttpSession session = req.getSession(true);
                session.setAttribute("loggedInUser", user);
                session.setMaxInactiveInterval(30 * 60);

                Cookie userCookie = new Cookie("lastUser", username);
                userCookie.setMaxAge(7 * 24 * 60 * 60);
                userCookie.setHttpOnly(true);
                resp.addCookie(userCookie);

                resp.sendRedirect(req.getContextPath() + "/dashboard");
            } else {
                req.setAttribute("error", "Invalid username or password.");
                req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", "System error. Please try again.");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
}
