package com.oceanview.service;

import com.oceanview.dao.DAOFactory;
import com.oceanview.dao.ReservationDAO;
import com.oceanview.model.Reservation;
import com.oceanview.model.RoomType;
import com.oceanview.util.ValidationUtil;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;

public class ReservationService {

    private final ReservationDAO reservationDAO;

    public ReservationService() {
        this.reservationDAO = DAOFactory.getInstance().getReservationDAO();
    }

    public ReservationService(ReservationDAO reservationDAO) {
        this.reservationDAO = reservationDAO;
    }

    public Reservation createReservation(String guestName, String address, String contactNumber,
                                         int roomTypeId, LocalDate checkIn, LocalDate checkOut)
            throws SQLException {

        if (ValidationUtil.isNullOrEmpty(guestName))
            throw new IllegalArgumentException("Guest name is required.");
        if (ValidationUtil.isNullOrEmpty(address))
            throw new IllegalArgumentException("Address is required.");
        if (!ValidationUtil.isValidContactNumber(contactNumber))
            throw new IllegalArgumentException("Contact number must be 10 digits.");
        if (!ValidationUtil.isValidDateRange(checkIn, checkOut))
            throw new IllegalArgumentException("Check-out date must be after check-in date.");
        if (!ValidationUtil.isCheckInFutureOrToday(checkIn))
            throw new IllegalArgumentException("Check-in date cannot be in the past.");

        RoomType roomType = reservationDAO.getRoomTypeById(roomTypeId);
        if (roomType == null)
            throw new IllegalArgumentException("Invalid room type selected.");

        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        double totalAmount = nights * roomType.getRatePerNight();

        Reservation reservation = new Reservation();
        reservation.setReservationNumber(reservationDAO.generateReservationNumber());
        reservation.setGuestName(guestName.trim());
        reservation.setAddress(address.trim());
        reservation.setContactNumber(contactNumber.trim());
        reservation.setRoomTypeId(roomTypeId);
        reservation.setRoomTypeName(roomType.getTypeName());
        reservation.setRatePerNight(roomType.getRatePerNight());
        reservation.setCheckInDate(checkIn);
        reservation.setCheckOutDate(checkOut);
        reservation.setTotalAmount(totalAmount);
        reservation.setStatus("CONFIRMED");

        reservationDAO.addReservation(reservation);
        return reservation;
    }

    public Reservation getReservation(String reservationNumber) throws SQLException {
        return reservationDAO.findByReservationNumber(reservationNumber);
    }

    public List<Reservation> getAllReservations() throws SQLException {
        return reservationDAO.findAll();
    }

    public List<RoomType> getRoomTypes() throws SQLException {
        return reservationDAO.getAllRoomTypes();
    }

    public Map<String, Object> getBill(String reservationNumber) throws SQLException {
        return reservationDAO.calculateBill(reservationNumber);
    }

    public List<Reservation> getDailyReservations() throws SQLException {
        return reservationDAO.getDailyReservations();
    }

    public List<Map<String, Object>> getMonthlyRevenue() throws SQLException {
        return reservationDAO.getMonthlyRevenue();
    }

    public List<Map<String, Object>> getRoomTypeRevenue() throws SQLException {
        return reservationDAO.getRoomTypeRevenue();
    }
}
