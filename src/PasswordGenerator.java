import java.util.Random;

public class PasswordGenerator {
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SPECIALS = "!@#$%^&*()-_=+[]{}|;:'\",.<>/?";

    public static String generatePassword(int length, boolean includeUpper, boolean includeDigits, boolean includeSpecials) {
        StringBuilder charPool = new StringBuilder(LOWERCASE);
        if (includeUpper) {
            charPool.append(UPPERCASE);
        }
        if (includeDigits) {
            charPool.append(DIGITS);
        }
        if (includeSpecials) {
            charPool.append(SPECIALS);
        }

        if (charPool.length() == 0) {
            System.out.println("No character types selected, using lowercase only.");
            charPool.append(LOWERCASE);
        }

        Random random = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(charPool.length());
            password.append(charPool.charAt(index));
        }

        return password.toString();
    }
}
