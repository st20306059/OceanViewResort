package com.oceanview.servlet;

import com.oceanview.model.Reservation;
import com.oceanview.service.ReservationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;

public class ReservationServlet extends HttpServlet {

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

        String action = req.getParameter("action");
        try {
            if ("view".equals(action)) {
                String resNum = req.getParameter("resNum");
                if (resNum != null && !resNum.isEmpty()) {
                    Reservation r = reservationService.getReservation(resNum.trim());
                    if (r != null) {
                        req.setAttribute("reservation", r);
                    } else {
                        req.setAttribute("error", "Reservation not found: " + resNum);
                    }
                }
                req.getRequestDispatcher("/WEB-INF/views/viewReservation.jsp").forward(req, resp);
            } else {
                req.setAttribute("roomTypes", reservationService.getRoomTypes());
                req.getRequestDispatcher("/WEB-INF/views/addReservation.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            req.setAttribute("error", "Error: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/addReservation.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String guestName = req.getParameter("guestName");
        String address = req.getParameter("address");
        String contactNumber = req.getParameter("contactNumber");
        String roomTypeIdStr = req.getParameter("roomTypeId");
        String checkInStr = req.getParameter("checkInDate");
        String checkOutStr = req.getParameter("checkOutDate");

        try {
            int roomTypeId = Integer.parseInt(roomTypeIdStr);
            LocalDate checkIn = LocalDate.parse(checkInStr);
            LocalDate checkOut = LocalDate.parse(checkOutStr);

            Reservation created = reservationService.createReservation(
                    guestName, address, contactNumber, roomTypeId, checkIn, checkOut);

            session.setAttribute("successMsg",
                    "Reservation " + created.getReservationNumber() + " created successfully!");
            resp.sendRedirect(req.getContextPath() + "/dashboard");

        } catch (IllegalArgumentException e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("prev_guestName", guestName);
            req.setAttribute("prev_address", address);
            req.setAttribute("prev_contact", contactNumber);
            try { req.setAttribute("roomTypes", reservationService.getRoomTypes()); } catch (Exception ignored) {}
            req.getRequestDispatcher("/WEB-INF/views/addReservation.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("error", "Error creating reservation: " + e.getMessage());
            try { req.setAttribute("roomTypes", reservationService.getRoomTypes()); } catch (Exception ignored) {}
            req.getRequestDispatcher("/WEB-INF/views/addReservation.jsp").forward(req, resp);
        }
    }
}
