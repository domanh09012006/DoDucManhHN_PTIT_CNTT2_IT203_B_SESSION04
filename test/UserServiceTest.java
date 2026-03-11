import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    UserService service;

    @BeforeEach
    void setUp() {
        service = new UserService();
    }
    @AfterEach
    void tearDown() {
    }
    // TC01: age = 18 (boundary hợp lệ)
    @Test
    void testAge18() {
        int age = 18;
        boolean result = service.checkRegistrationAge(age);
        assertEquals(true, result);
    }

    // TC02: age = 17 (không đủ tuổi)
    @Test
    void testAge17() {
        int age = 17;
        boolean result = service.checkRegistrationAge(age);
        assertEquals(false, result);
    }

    // TC03: age = -1 (ngoại lệ)
    @Test
    void testNegativeAge() {
        int age = -1;
        assertThrows(IllegalArgumentException.class, () -> {
            service.checkRegistrationAge(age);
        });
    }
}