import java.text.DecimalFormat;
import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class CurrentSpeed {

    // Create a static method named currentSpeed that accepts target, rate, and minutes that returns the current speed as a double.
    public static double currentSpeed(int target, int rate, int minutes) {
        // Calculate and return the current speed.
        return target / Math.pow(1 + rate / 100.0, minutes);
    }

    public static void main(String[] args) {
        // Scanner and Decimal Format
        Scanner input = new Scanner(System.in);
        DecimalFormat dFormat = new DecimalFormat("#,###.00");

        // Get the target speed as a double
        System.out.println("Enter target speed:");
        int targetSpeed = input.nextInt(); input.nextLine();

        // Get the rate of increase and convert it to decimal notation as a double.
        System.err.println("\nRate of speed increase per minute:");
        int speedRate = input.nextInt(); input.nextLine();

        // Get the number of minutes until the spacecraft reaches target speed as a double
        System.err.println("\nMinutes until target speed achieved:");
        int minutes = input.nextInt(); input.nextLine();

        // Close the keyboard
        input.close();

        // Call the currentSpeed method passing target, rate, and minutes.
        double currentSpeed = currentSpeed(targetSpeed, speedRate, minutes);

        // Display the result.      https://chatgpt.com/share/68de891d-d534-800c-91d6-28588854cb57
        System.err.println("\n\nCurrent speed: " + dFormat.format(currentSpeed) + "\n");

        System.exit(0);
    }
}