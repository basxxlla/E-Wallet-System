package app;

public class InputValidator {
    private InputValidator() {
        throw new UnsupportedOperationException("InputValidator is a utility class.");
    }

    public static boolean notEmpty(String value) {
        return value != null && !value.isBlank();
    }

    public static boolean isPositiveAmount(double amount) {
        return amount > 0;
    }

    public static double parsePositiveAmount(String input) {
        try {
            double value = Double.parseDouble(input.trim());
            return isPositiveAmount(value) ? value : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static boolean isAdult(int age) {
        return age >= 18;
    }

    public static int parseAdultAge(String input) {
        try {
            int age = Integer.parseInt(input.trim());
            return isAdult(age) ? age : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static boolean isEgyptPhone(String phone) {
        if (phone == null) return false;
        return phone.matches("^01[0-9]{9}$");
    }

    public static boolean isStrongPassword(String password) {
        if (password == null || password.length() < 8) return false;

        boolean hasUpper   = false;
        boolean hasDigit   = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if      (Character.isUpperCase(c))
                hasUpper   = true;
            else if (Character.isDigit(c))
                hasDigit   = true;
            else if (!Character.isLetterOrDigit(c))
                hasSpecial = true;
        }

        return hasUpper && hasDigit && hasSpecial;
    }

    public static String passwordFailReason(String password) {
        if (password == null || password.length() < 8) {
            return "Password must be at least 8 characters long.";
        }

        boolean hasUpper   = false;
        boolean hasDigit   = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if      (Character.isUpperCase(c))
                hasUpper   = true;
            else if (Character.isDigit(c))
                hasDigit   = true;
            else if (!Character.isLetterOrDigit(c))
                hasSpecial = true;
        }

        if (!hasUpper)
            return "Password must contain at least one uppercase letter.";
        if (!hasDigit)
            return "Password must contain at least one digit (0–9).";
        if (!hasSpecial)
            return "Password must contain at least one special character (e.g. !, @, #).";

        return null; // valid
    }

    public static boolean isValidUsernameFormat(String username) {
        if (username == null || username.length() < 3 || username.length() > 20) return false;
        return Character.isUpperCase(username.charAt(0));
    }
}
