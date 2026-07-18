package src.utility;

public class Validator {

    // Check empty input

    public static boolean isEmpty(String value) {

        return value == null ||
                value.trim().isEmpty();

    }

    // Email validation

    public static boolean isValidEmail(String email) {

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    }

    // Password validation

    public static boolean isValidPassword(String password) {

        return password.length() >= 4;

    }

    // Check only alphabets

    public static boolean isValidName(String name) {

        return name.matches(
                "[a-zA-Z ]+");

    }

}