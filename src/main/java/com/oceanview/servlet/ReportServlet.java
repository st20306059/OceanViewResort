package com.oceanview.servlet;

import com.oceanview.model.User;
import com.oceanview.service.ReservationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class ReportServlet extends HttpServlet {

    private ReservationService reservationService;

    @Override
    public void init() {
        reservationService = new ReservationService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        User user = (User) session.getAttribute("loggedInUser");
        if (!user.isAdmin()) {
            resp.sendRedirect(req.getContextPath() + "/dashboard");
            return;
        }
        try {
            req.setAttribute("dailyReservations", reservationService.getDailyReservations());
            req.setAttribute("monthlyRevenue", reservationService.getMonthlyRevenue());
            req.setAttribute("roomTypeRevenue", reservationService.getRoomTypeRevenue());
            req.getRequestDispatcher("/WEB-INF/views/reports.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("error", "Error loading reports: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/reports.jsp").forward(req, resp);
        }
    }
}
