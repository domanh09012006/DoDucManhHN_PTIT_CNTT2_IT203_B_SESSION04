import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserValidatorTest {
    UserValidator validator;
    @BeforeEach
    void setUp() {
        validator = new UserValidator();
    }
    @AfterEach
    void tearDown() {
    }

    // TC01: username hợp lệ
    @Test
    void testValidUsername() {
        String username = "user123";
        boolean result = validator.isValidUsername(username);
        assertTrue(result);
    }

    // TC02: username quá ngắn
    @Test
    void testUsernameTooShort() {
        String username = "abc";
        boolean result = validator.isValidUsername(username);
        assertFalse(result);
    }

    // TC03: username chứa khoảng trắng
    @Test
    void testUsernameHasSpace() {
        String username = "user name";
        boolean result = validator.isValidUsername(username);
        assertFalse(result);
    }
}