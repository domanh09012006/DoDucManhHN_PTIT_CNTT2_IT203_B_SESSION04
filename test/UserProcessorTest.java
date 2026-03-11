import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserProcessorTest {
    UserProcessor processor;
    @BeforeEach
    void setUp() {
        processor = new UserProcessor();
    }
    @AfterEach
    void tearDown() {
    }
    // Email hợp lệ
    @Test
    void testValidEmail() {
        String email = "user@gmail.com";
        String result = processor.processEmail(email);
        assertEquals("user@gmail.com", result);
    }
    // Email thiếu ký tự @
    @Test
    void testEmailMissingAtSymbol() {
        String email = "usergmail.com";
        assertThrows(IllegalArgumentException.class, () -> {
            processor.processEmail(email);
        });
    }
    // Email có @ nhưng không có domain
    @Test
    void testEmailMissingDomain() {
        String email = "user@";
        assertThrows(IllegalArgumentException.class, () -> {
            processor.processEmail(email);
        });
    }
    // Kiểm tra chuyển về lowercase
    @Test
    void testEmailLowercaseConversion() {
        String email = "Example@Gmail.com";
        String result = processor.processEmail(email);
        assertEquals("example@gmail.com", result);
    }
}