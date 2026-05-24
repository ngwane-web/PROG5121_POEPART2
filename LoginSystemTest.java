import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginSystemTest {

    @Test
    public void testValidateUser_ValidUsername() {
        // Must contain '_' and be 5 characters or less
        assertTrue(LoginSystem.validateUser("usr_1"));
    }

    @Test
    public void testValidateUser_InvalidUsername() {
        // Missing underscore
        assertFalse(LoginSystem.validateUser("user1"));
        // Too long (greater than 5 characters)
        assertFalse(LoginSystem.validateUser("user_12"));
    }

    @Test
    public void testCheckPass_ValidPassword() {
        // At least 8 characters, contains uppercase letter and digit
        assertTrue(LoginSystem.checkPass("SecurePass1"));
    }

    @Test
    public void testCheckPass_InvalidPassword() {
        // Missing a number
        assertFalse(LoginSystem.checkPass("SecurePass"));
        // Too short (less than 8 characters)
        assertFalse(LoginSystem.checkPass("P123"));
    }

    @Test
    public void testIsPhoneValid_ValidPhone() {
        // Must start with +27 followed by exactly 9 digits
        assertTrue(LoginSystem.isPhoneValid("+27718695002"));
    }

    @Test
    public void testIsPhoneValid_InvalidPhone() {
        // Wrong country code prefix
        assertFalse(LoginSystem.isPhoneValid("+12345678901"));
        // Too short
        assertFalse(LoginSystem.isPhoneValid("+271234"));
    }
}