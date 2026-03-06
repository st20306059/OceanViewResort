package com.oceanview.servlet;

import com.oceanview.service.ReservationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Map;

public class BillingServlet extends HttpServlet {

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
        String resNum = req.getParameter("resNum");
        if (resNum != null && !resNum.isEmpty()) {
            try {
                Map<String, Object> bill = reservationService.getBill(resNum.trim());
                if (bill != null) {
                    req.setAttribute("bill", bill);
                } else {
                    req.setAttribute("error", "Reservation not found: " + resNum);
                }
            } catch (Exception e) {
                req.setAttribute("error", "Error generating bill: " + e.getMessage());
            }
        }
        req.getRequestDispatcher("/WEB-INF/views/billing.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }
}
