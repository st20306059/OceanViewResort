package com.oceanview.dao;

import com.oceanview.model.Reservation;
import com.oceanview.model.RoomType;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface ReservationDAO {
    void addReservation(Reservation reservation) throws SQLException;
    Reservation findByReservationNumber(String reservationNumber) throws SQLException;
    List<Reservation> findAll() throws SQLException;
    List<RoomType> getAllRoomTypes() throws SQLException;
    RoomType getRoomTypeById(int id) throws SQLException;
    String generateReservationNumber() throws SQLException;
    List<Reservation> getDailyReservations() throws SQLException;
    List<Map<String, Object>> getMonthlyRevenue() throws SQLException;
    List<Map<String, Object>> getRoomTypeRevenue() throws SQLException;
    Map<String, Object> calculateBill(String reservationNumber) throws SQLException;
}
