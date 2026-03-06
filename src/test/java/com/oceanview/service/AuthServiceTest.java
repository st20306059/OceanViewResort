package com.oceanview.service;

import com.oceanview.dao.UserDAO;
import com.oceanview.model.User;
import com.oceanview.util.PasswordUtil;
import org.junit.jupiter.api.*;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Auth Service Tests")
class AuthServiceTest {

    private UserDAO mockDAO;
    private AuthService service;

    @BeforeEach
    void setUp() throws Exception {
        mockDAO = Mockito.mock(UserDAO.class);
        service = new AuthService(mockDAO);

        User admin = new User(1, "admin", PasswordUtil.hash("admin123"), "ADMIN");
        User staff = new User(2, "staff", PasswordUtil.hash("staff123"), "STAFF");

        when(mockDAO.findByUsername("admin")).thenReturn(admin);
        when(mockDAO.findByUsername("staff")).thenReturn(staff);
        when(mockDAO.findByUsername("unknown")).thenReturn(null);
    }

    @Test
    @DisplayName("TC01 - Valid credentials return User")
    void testValidLogin() throws Exception {
        User result = service.authenticate("admin", "admin123");
        assertNotNull(result);
        assertEquals("admin", result.getUsername());
    }

    @Test
    @DisplayName("TC02 - Wrong password returns null")
    void testWrongPassword() throws Exception {
        User result = service.authenticate("admin", "wrongpass");
        assertNull(result);
    }

    @Test
    @DisplayName("TC03 - Non-existent username returns null")
    void testUnknownUser() throws Exception {
        User result = service.authenticate("unknown", "password");
        assertNull(result);
    }

    @Test
    @DisplayName("TC04 - Null username returns null")
    void testNullUsername() throws Exception {
        User result = service.authenticate(null, "password");
        assertNull(result);
    }

    @Test
    @DisplayName("TC05 - Null password returns null")
    void testNullPassword() throws Exception {
        User result = service.authenticate("admin", null);
        assertNull(result);
    }

    @Test
    @DisplayName("TC06 - Admin role correctly identified")
    void testAdminRole() throws Exception {
        User result = service.authenticate("admin", "admin123");
        assertNotNull(result);
        assertTrue(result.isAdmin());
    }

    @Test
    @DisplayName("TC07 - Staff role is not admin")
    void testStaffNotAdmin() throws Exception {
        User result = service.authenticate("staff", "staff123");
        assertNotNull(result);
        assertFalse(result.isAdmin());
    }
}
