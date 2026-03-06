package com.oceanview.dao;

import com.oceanview.model.Reservation;
import com.oceanview.model.RoomType;
import com.oceanview.util.DBConnection;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReservationDAOImpl implements ReservationDAO {

    @Override
    public void addReservation(Reservation reservation) throws SQLException {
        String sql = "INSERT INTO reservations (reservation_number, guest_name, address, contact_number, " +
                     "room_type_id, check_in_date, check_out_date, total_amount, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, reservation.getReservationNumber());
            ps.setString(2, reservation.getGuestName());
            ps.setString(3, reservation.getAddress());
            ps.setString(4, reservation.getContactNumber());
            ps.setInt(5, reservation.getRoomTypeId());
            ps.setDate(6, Date.valueOf(reservation.getCheckInDate()));
            ps.setDate(7, Date.valueOf(reservation.getCheckOutDate()));
            ps.setDouble(8, reservation.getTotalAmount());
            ps.setString(9, reservation.getStatus());
            ps.executeUpdate();
        }
    }

    @Override
    public Reservation findByReservationNumber(String reservationNumber) throws SQLException {
        String sql = "SELECT r.*, rt.type_name, rt.rate_per_night " +
                     "FROM reservations r JOIN room_types rt ON r.room_type_id = rt.id " +
                     "WHERE r.reservation_number = ?";
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, reservationNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapReservation(rs);
            }
        }
        return null;
    }

    @Override
    public List<Reservation> findAll() throws SQLException {
        String sql = "SELECT r.*, rt.type_name, rt.rate_per_night " +
                     "FROM reservations r JOIN room_types rt ON r.room_type_id = rt.id " +
                     "ORDER BY r.id DESC";
        List<Reservation> list = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapReservation(rs));
        }
        return list;
    }

    @Override
    public List<RoomType> getAllRoomTypes() throws SQLException {
        String sql = "SELECT id, type_name, rate_per_night FROM room_types ORDER BY rate_per_night";
        List<RoomType> list = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new RoomType(rs.getInt("id"), rs.getString("type_name"), rs.getDouble("rate_per_night")));
            }
        }
        return list;
    }

    @Override
    public RoomType getRoomTypeById(int id) throws SQLException {
        String sql = "SELECT id, type_name, rate_per_night FROM room_types WHERE id = ?";
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return new RoomType(rs.getInt("id"), rs.getString("type_name"), rs.getDouble("rate_per_night"));
            }
        }
        return null;
    }

    @Override
    public String generateReservationNumber() throws SQLException {
        String sql = "SELECT COUNT(*) FROM reservations";
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                int count = rs.getInt(1) + 1;
                return String.format("RES-%d-%04d", LocalDate.now().getYear(), count);
            }
        }
        return "RES-" + LocalDate.now().getYear() + "-0001";
    }

    @Override
    public List<Reservation> getDailyReservations() throws SQLException {
        String sql = "SELECT r.*, rt.type_name, rt.rate_per_night FROM reservations r " +
                     "JOIN room_types rt ON r.room_type_id = rt.id " +
                     "WHERE r.check_in_date = CURDATE() OR r.check_out_date = CURDATE() " +
                     "ORDER BY r.check_in_date";
        List<Reservation> list = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapReservation(rs));
        }
        return list;
    }

    @Override
    public List<Map<String, Object>> getMonthlyRevenue() throws SQLException {
        String sql = "SELECT YEAR(check_in_date) AS year, MONTH(check_in_date) AS month, " +
                     "COUNT(*) AS totalReservations, SUM(total_amount) AS totalRevenue " +
                     "FROM reservations WHERE status != 'CANCELLED' " +
                     "GROUP BY YEAR(check_in_date), MONTH(check_in_date) ORDER BY year DESC, month DESC";
        List<Map<String, Object>> list = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("year", rs.getInt("year"));
                row.put("month", rs.getInt("month"));
                row.put("totalReservations", rs.getInt("totalReservations"));
                row.put("totalRevenue", rs.getDouble("totalRevenue"));
                list.add(row);
            }
        }
        return list;
    }

    @Override
    public List<Map<String, Object>> getRoomTypeRevenue() throws SQLException {
        String sql = "SELECT rt.type_name AS typeName, COUNT(r.id) AS bookings, " +
                     "SUM(r.total_amount) AS revenue FROM reservations r " +
                     "JOIN room_types rt ON r.room_type_id = rt.id " +
                     "WHERE r.status != 'CANCELLED' GROUP BY rt.type_name ORDER BY revenue DESC";
        List<Map<String, Object>> list = new ArrayList<>();
        Connection conn = DBConnection.getInstance().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> row = new LinkedHashMap<>();
                row.put("typeName", rs.getString("typeName"));
                row.put("bookings", rs.getInt("bookings"));
                row.put("revenue", rs.getDouble("revenue"));
                list.add(row);
            }
        }
        return list;
    }

    @Override
    public Map<String, Object> calculateBill(String reservationNumber) throws SQLException {
        String sql = "{CALL sp_calculate_bill(?, ?, ?, ?)}";
        Connection conn = DBConnection.getInstance().getConnection();
        try (CallableStatement cs = conn.prepareCall(sql)) {
            cs.setString(1, reservationNumber);
            cs.registerOutParameter(2, Types.DECIMAL);
            cs.registerOutParameter(3, Types.DECIMAL);
            cs.registerOutParameter(4, Types.DECIMAL);
            cs.execute();

            Reservation r = findByReservationNumber(reservationNumber);
            Map<String, Object> bill = new LinkedHashMap<>();
            if (r != null) {
                bill.put("reservationNumber", r.getReservationNumber());
                bill.put("guestName", r.getGuestName());
                bill.put("address", r.getAddress());
                bill.put("contactNumber", r.getContactNumber());
                bill.put("roomType", r.getRoomTypeName());
                bill.put("checkIn", r.getCheckInDate());
                bill.put("checkOut", r.getCheckOutDate());
                bill.put("nights", r.getNights());
                bill.put("ratePerNight", r.getRatePerNight());
            }
            bill.put("subtotal", cs.getDouble(2));
            bill.put("tax", cs.getDouble(3));
            bill.put("total", cs.getDouble(4));
            return bill;
        }
    }

    private Reservation mapReservation(ResultSet rs) throws SQLException {
        Reservation r = new Reservation();
        r.setId(rs.getInt("id"));
        r.setReservationNumber(rs.getString("reservation_number"));
        r.setGuestName(rs.getString("guest_name"));
        r.setAddress(rs.getString("address"));
        r.setContactNumber(rs.getString("contact_number"));
        r.setRoomTypeId(rs.getInt("room_type_id"));
        r.setRoomTypeName(rs.getString("type_name"));
        r.setRatePerNight(rs.getDouble("rate_per_night"));
        r.setCheckInDate(rs.getDate("check_in_date").toLocalDate());
        r.setCheckOutDate(rs.getDate("check_out_date").toLocalDate());
        r.setTotalAmount(rs.getDouble("total_amount"));
        r.setStatus(rs.getString("status"));
        return r;
    }
}
