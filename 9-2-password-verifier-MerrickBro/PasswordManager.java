// This class is correct. Do not modify. -= Modified a teensy tiny bit, apologies. =-
import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class PasswordManager {

    public static void main(String[] args) {
        String input;  // To hold keyboard input
        Scanner keyboard = new Scanner(System.in);

        // Get a password string.
        System.out.println("Enter a password");
        input = keyboard.nextLine();

        // Determine whether the password is valid or not.
        if (!PasswordVerifier.isValid(input))
            System.out.println("Invalid password.");
        else
            System.out.println("Valid password");

        // Exit the applicaton.
        keyboard.close();
        System.exit(0);
    }
}
