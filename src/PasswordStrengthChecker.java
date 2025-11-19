public class PasswordStrengthChecker {

    public static String checkPasswordStrength(String password) {
        int length = password.length();
        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;

        for (char ch : password.toCharArray()) {
            if (Character.isUpperCase(ch)) hasUpper = true;
            else if (Character.isLowerCase(ch)) hasLower = true;
            else if (Character.isDigit(ch)) hasDigit = true;
            else hasSpecial = true;
        }

        int score = 0;

        // Length scoring
        if (length >= 8) score++;
        if (length >= 12) score++;

        // Variety scoring
        int variety = 0;
        if (hasLower) variety++;
        if (hasUpper) variety++;
        if (hasDigit) variety++;
        if (hasSpecial) variety++;

        if (variety >= 2) score++;
        if (variety >= 3) score++;
        if (variety == 4) score++;

        if (score <= 2) return "Weak";
        else if (score == 3 || score == 4) return "Moderate";
        else return "Strong";
    }
}
