/*
 1. Write a program to validate a password with rules:
Minimum 8 characters
At least one digit
At least one uppercase letter
 */
import java.util.Scanner;

public class PasswordValidator {

    static boolean isValid(String password) {
        if (password.length() < 8) {
            return false;
        }

        boolean hasDigit = false;
        boolean hasUpper = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isDigit(ch)) {
                hasDigit = true;
            } else if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }
        }

        return hasDigit && hasUpper;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a password: ");
        String password = sc.nextLine();

        if (isValid(password)) {
            System.out.println("Valid password");
        } else {
            System.out.println("Invalid password");

            if (password.length() < 8) {
                System.out.println("- Must be at least 8 characters long");
            }
            if (!password.matches(".*\\d.*")) {
                System.out.println("- Must contain at least one digit");
            }
            if (!password.matches(".*[A-Z].*")) {
                System.out.println("- Must contain at least one uppercase letter");
            }
        }

        sc.close();
    }
}