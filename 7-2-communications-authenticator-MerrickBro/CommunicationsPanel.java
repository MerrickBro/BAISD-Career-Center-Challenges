import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class CommunicationsPanel {
    public static void main(String[] args) {
        // Variables and scanner
        Scanner scanner = new Scanner(System.in);
        int securityNumber;

        // Create a SecurityAuthenticator object named authenticator.
        SecurityAuthenticator authenticator = new SecurityAuthenticator();

        // Ask the user to "Enter your security authentication number: " and get the input.
        System.out.println("Enter your security authentication number: ");
        securityNumber = scanner.nextInt();
        scanner.nextLine();

        // Use the isValid method from authenticator to determine if the number is valid.
        if (authenticator.isValid(securityNumber)) {
            System.out.println("That's a valid security authentication number.");
        } else {
            System.out.println("That's an INVALID security authentication number.");
        }
        // If valid, display: "That's a valid security authentication number."
        // If invalid, display: "That's an INVALID security authentication number."

        // Close the scanner and exit the application.
        scanner.close();
        System.exit(0);
    }
}
