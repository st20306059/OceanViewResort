package com.oceanview.service;

import com.oceanview.dao.ReservationDAO;
import com.oceanview.model.Reservation;
import com.oceanview.model.RoomType;
import org.junit.jupiter.api.*;
import org.mockito.Mockito;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@DisplayName("Reservation Service Tests")
class ReservationServiceTest {

    private ReservationDAO mockDAO;
    private ReservationService service;

    @BeforeEach
    void setUp() throws Exception {
        mockDAO = Mockito.mock(ReservationDAO.class);
        service = new ReservationService(mockDAO);

        RoomType roomType = new RoomType(1, "Deluxe", 12500.00);
        when(mockDAO.getRoomTypeById(1)).thenReturn(roomType);
        when(mockDAO.generateReservationNumber()).thenReturn("RES-2025-0001");
    }

    @Test
    @DisplayName("TC01 - Valid reservation created successfully")
    void testCreateValidReservation() throws Exception {
        LocalDate checkIn = LocalDate.now().plusDays(2);
        LocalDate checkOut = checkIn.plusDays(3);

        Reservation result = service.createReservation(
                "Amara Silva", "45 Beach Road, Galle", "0771234567", 1, checkIn, checkOut);

        assertNotNull(result);
        assertEquals("RES-2025-0001", result.getReservationNumber());
        assertEquals("Amara Silva", result.getGuestName());
        assertEquals(3, result.getNights());
        assertEquals(37500.00, result.getTotalAmount(), 0.01);
        verify(mockDAO, times(1)).addReservation(any(Reservation.class));
    }

    @Test
    @DisplayName("TC02 - Empty guest name throws IllegalArgumentException")
    void testEmptyGuestNameThrows() {
        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = checkIn.plusDays(2);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                service.createReservation("", "Address", "0771234567", 1, checkIn, checkOut));

        assertEquals("Guest name is required.", ex.getMessage());
    }

    @Test
    @DisplayName("TC03 - Invalid contact number throws exception")
    void testInvalidContactNumber() {
        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = checkIn.plusDays(2);

        assertThrows(IllegalArgumentException.class, () ->
                service.createReservation("John Doe", "Address", "12345", 1, checkIn, checkOut));
    }

    @Test
    @DisplayName("TC04 - Check-out before check-in throws exception")
    void testCheckOutBeforeCheckIn() {
        LocalDate checkIn = LocalDate.now().plusDays(3);
        LocalDate checkOut = checkIn.minusDays(1);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                service.createReservation("John", "Address", "0771234567", 1, checkIn, checkOut));

        assertEquals("Check-out date must be after check-in date.", ex.getMessage());
    }

    @Test
    @DisplayName("TC05 - Past check-in date throws exception")
    void testPastCheckInDate() {
        LocalDate checkIn = LocalDate.now().minusDays(1);
        LocalDate checkOut = LocalDate.now().plusDays(2);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                service.createReservation("John", "Address", "0771234567", 1, checkIn, checkOut));

        assertEquals("Check-in date cannot be in the past.", ex.getMessage());
    }

    @Test
    @DisplayName("TC06 - Invalid room type throws exception")
    void testInvalidRoomType() throws Exception {
        when(mockDAO.getRoomTypeById(99)).thenReturn(null);
        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = checkIn.plusDays(2);

        assertThrows(IllegalArgumentException.class, () ->
                service.createReservation("John", "Address", "0771234567", 99, checkIn, checkOut));
    }

    @Test
    @DisplayName("TC07 - Correct total for multiple nights")
    void testTotalAmountCalculation() throws Exception {
        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = checkIn.plusDays(5);

        Reservation result = service.createReservation(
                "Nimal Perera", "12 Hill St, Colombo", "0712345678", 1, checkIn, checkOut);

        assertEquals(62500.00, result.getTotalAmount(), 0.01);
    }

    @Test
    @DisplayName("TC08 - Null guest name throws exception")
    void testNullGuestName() {
        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = checkIn.plusDays(2);

        assertThrows(IllegalArgumentException.class, () ->
                service.createReservation(null, "Address", "0771234567", 1, checkIn, checkOut));
    }

    @Test
    @DisplayName("TC09 - Contact with letters throws exception")
    void testContactWithLetters() {
        LocalDate checkIn = LocalDate.now().plusDays(1);
        LocalDate checkOut = checkIn.plusDays(2);

        assertThrows(IllegalArgumentException.class, () ->
                service.createReservation("John", "Address", "077-123-456", 1, checkIn, checkOut));
    }

    @Test
    @DisplayName("TC10 - getReservation delegates to DAO")
    void testGetReservation() throws Exception {
        Reservation mockRes = new Reservation();
        mockRes.setReservationNumber("RES-2025-0001");
        when(mockDAO.findByReservationNumber("RES-2025-0001")).thenReturn(mockRes);

        Reservation result = service.getReservation("RES-2025-0001");
        assertNotNull(result);
        assertEquals("RES-2025-0001", result.getReservationNumber());
    }
}
