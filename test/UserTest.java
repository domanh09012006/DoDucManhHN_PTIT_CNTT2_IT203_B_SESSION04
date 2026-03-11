import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {
    User user;
    @BeforeEach
    void setUp() {
        user = new User("ADMIN");
    }
    @AfterEach
    void tearDown() {
        user = null;
    }
    @Test
    void getRole() {
        String role = user.getRole();
        assertEquals("ADMIN", role);
    }
    @Test
    void getModeratorRole() {
        User user = new User("MODERATOR");
        assertEquals("MODERATOR", user.getRole());
    }
    @Test
    void getUserRole() {
        User user = new User("USER");
        assertEquals("USER", user.getRole());
    }
}