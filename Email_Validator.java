import java.util.Scanner;
import java.util.regex.Pattern;

public class Email_Validator {

    static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";

    public static boolean isValidEmail(String email) {
        return Pattern.matches(EMAIL_REGEX, email);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an email address to validate:");
        String email = sc.nextLine();

        if (isValidEmail(email)) {
            System.out.println("✅ Valid Email Address");
        } else {
            System.out.println("⚠️ Invalid Email Address");
        }

    }
}
