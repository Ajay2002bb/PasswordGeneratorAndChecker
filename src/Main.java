import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Password Generator and Strength Checker");
        System.out.println("---------------------------------------");

        int length = 0;
        // Input validation loop for password length
        while (true) {
            System.out.print("Enter desired password length (e.g. 8-20): ");
            if (scanner.hasNextInt()) {
                length = scanner.nextInt();
                scanner.nextLine(); // consume newline
                if (length >= 1) {
                    break; // valid length entered
                } else {
                    System.out.println("Please enter a positive integer for password length.");
                }
            } else {
                System.out.println("Invalid input. Please enter an integer for password length.");
                scanner.nextLine(); // discard invalid input
            }
        }

        System.out.print("Include uppercase letters? (yes/no): ");
        boolean includeUpper = scanner.nextLine().equalsIgnoreCase("yes");

        System.out.print("Include digits? (yes/no): ");
        boolean includeDigits = scanner.nextLine().equalsIgnoreCase("yes");

        System.out.print("Include special characters? (yes/no): ");
        boolean includeSpecials = scanner.nextLine().equalsIgnoreCase("yes");

        // Generate password
        String password = PasswordGenerator.generatePassword(length, includeUpper, includeDigits, includeSpecials);
        System.out.println("\nGenerated Password: " + password);

        // Check password strength
        String strength = PasswordStrengthChecker.checkPasswordStrength(password);
        System.out.println("Password Strength: " + strength);

        System.out.print("\nEnter your own password to check strength (or press Enter to skip): ");
        String userPass = scanner.nextLine();
        if (!userPass.isEmpty()) {
            String userStrength = PasswordStrengthChecker.checkPasswordStrength(userPass);
            System.out.println("Your Password Strength: " + userStrength);
        }

        scanner.close();
    }
}
