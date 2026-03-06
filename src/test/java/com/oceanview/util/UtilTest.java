package com.oceanview.util;

import org.junit.jupiter.api.*;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Utility Class Tests")
class UtilTest {

    @Test @DisplayName("TC01 - Null string is empty")
    void testNullIsEmpty() { assertTrue(ValidationUtil.isNullOrEmpty(null)); }

    @Test @DisplayName("TC02 - Blank string is empty")
    void testBlankIsEmpty() { assertTrue(ValidationUtil.isNullOrEmpty("   ")); }

    @Test @DisplayName("TC03 - Valid string is not empty")
    void testValidStringNotEmpty() { assertFalse(ValidationUtil.isNullOrEmpty("John")); }

    @Test @DisplayName("TC04 - Valid 10-digit contact")
    void testValidContact() { assertTrue(ValidationUtil.isValidContactNumber("0771234567")); }

    @Test @DisplayName("TC05 - Short contact fails")
    void testShortContact() { assertFalse(ValidationUtil.isValidContactNumber("07712345")); }

    @Test @DisplayName("TC06 - Letters in contact fail")
    void testLettersInContact() { assertFalse(ValidationUtil.isValidContactNumber("077ABCDEFG")); }

    @Test @DisplayName("TC07 - Valid date range passes")
    void testValidDateRange() {
        assertTrue(ValidationUtil.isValidDateRange(LocalDate.now(), LocalDate.now().plusDays(2)));
    }

    @Test @DisplayName("TC08 - Same date range fails")
    void testSameDateRange() {
        LocalDate d = LocalDate.now();
        assertFalse(ValidationUtil.isValidDateRange(d, d));
    }

    @Test @DisplayName("TC09 - Reversed date range fails")
    void testReversedDateRange() {
        assertFalse(ValidationUtil.isValidDateRange(LocalDate.now().plusDays(3), LocalDate.now()));
    }

    @Test @DisplayName("TC10 - Today is valid check-in")
    void testTodayIsValid() { assertTrue(ValidationUtil.isCheckInFutureOrToday(LocalDate.now())); }

    @Test @DisplayName("TC11 - Yesterday fails check-in")
    void testYesterdayFails() { assertFalse(ValidationUtil.isCheckInFutureOrToday(LocalDate.now().minusDays(1))); }

    @Test @DisplayName("TC12 - Sanitise removes XSS")
    void testSanitise() {
        String result = ValidationUtil.sanitise("<script>alert('xss')</script>");
        assertFalse(result.contains("<script>"));
    }

    @Test @DisplayName("TC13 - Hash is consistent")
    void testHashConsistency() {
        assertEquals(PasswordUtil.hash("admin123"), PasswordUtil.hash("admin123"));
    }

    @Test @DisplayName("TC14 - Different passwords produce different hashes")
    void testHashDifference() {
        assertNotEquals(PasswordUtil.hash("admin123"), PasswordUtil.hash("staff123"));
    }

    @Test @DisplayName("TC15 - Verify correct password passes")
    void testVerifyCorrect() { assertTrue(PasswordUtil.verify("admin123", PasswordUtil.hash("admin123"))); }

    @Test @DisplayName("TC16 - Verify wrong password fails")
    void testVerifyWrong() { assertFalse(PasswordUtil.verify("wrongpass", PasswordUtil.hash("admin123"))); }
}
