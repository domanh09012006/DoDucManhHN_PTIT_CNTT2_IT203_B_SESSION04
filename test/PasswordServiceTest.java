import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class PasswordServiceTest {
    PasswordService service;
    @BeforeEach
    void setUp() {
        service = new PasswordService();
    }
    @AfterEach
    void tearDown() {
    }
    @Test
    void evaluatePasswordStrength() {
        assertAll(
                // TC01: đủ điều kiện
                () -> assertEquals("Mạnh",
                        service.evaluatePasswordStrength("Abc123!@")),
                // TC02: thiếu chữ hoa
                () -> assertEquals("Trung bình",
                        service.evaluatePasswordStrength("abc123!@")),
                // TC03: thiếu chữ thường
                () -> assertEquals("Trung bình",
                        service.evaluatePasswordStrength("ABC123!@")),
                // TC04: thiếu số
                () -> assertEquals("Trung bình",
                        service.evaluatePasswordStrength("Abcdef!@")),
                // TC05: thiếu ký tự đặc biệt
                () -> assertEquals("Trung bình",
                        service.evaluatePasswordStrength("Abc12345")),
                // TC06: quá ngắn
                () -> assertEquals("Yếu",
                        service.evaluatePasswordStrength("Ab1!")),
                // TC07: chỉ chữ thường
                () -> assertEquals("Yếu",
                        service.evaluatePasswordStrength("password")),
                // TC08: chữ hoa và số
                () -> assertEquals("Yếu",
                        service.evaluatePasswordStrength("ABC12345"))
        );
    }
}