public class PasswordService {
    public String evaluatePasswordStrength(String password) {
        if (password.length() < 8) {
            return "Yếu";
        }
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (Character.isDigit(c)) {
                hasNumber = true;
            } else {
                hasSpecial = true;
            }
        }
        if (hasUpper && hasLower && hasNumber && hasSpecial) {
            return "Mạnh";
        }
        if (hasUpper || hasLower || hasNumber || hasSpecial) {
            return "Trung bình";
        }
        return "Yếu";
    }
}