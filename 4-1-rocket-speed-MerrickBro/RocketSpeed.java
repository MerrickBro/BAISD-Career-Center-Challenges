import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class RocketSpeed {

    public static void main(String[] args) {
        // Variables for current speed, total speed, max seconds, and current seconds.
        // Get the maximum number of seconds.
        int maxSeconds = 0;
        int seconds;
        double currentSpeed;
        double finalSpeed;
        int m_km = 1000;
        
        // Validate the input.
        maxSeconds = secondsInput(maxSeconds);        
        
        // Initialize the seconds counter to 1.
        seconds = 1;
        // Initialize the speed accumulator for the first second of the burn (100m/s).
        currentSpeed = 100;
        // Initialize the total speed accumulator.

        // Display the report header.
        System.out.println("Seconds\t\tSpeed");
        // Display the speed report using a loop.
        for(int j = 0; j < maxSeconds; j++) {
            // Display the seconds number and speed of the rocket.
            System.out.println(seconds + "\t\t" + currentSpeed/m_km + "km/s");
            // Increment for the next second.
            seconds++;
            // Double the speed.
            currentSpeed *= 2;
        }
        finalSpeed = currentSpeed/2;
        // Display the final speed.
        System.out.println("\nFinal speed:\t" + finalSpeed/m_km +"km/s\n");
        // Close the program
        System.exit(0);
    }
    public static int secondsInput(int a) {
        // Create a Scanner object for keyboard input.
        Scanner input = new Scanner(System.in);
        System.out.println("How many seconds is the burn?");
        a = input.nextInt();
        input.nextLine();
        // Check to see if the input is larger than 0.
        if (a < 1) {
            // If it is not, tell the user to enter another number.
            System.out.println("The number of seconds must be at least 1.");
            a = secondsInput(a);
        } else {
            // Otherwise, accept the input.
        }
        // Close the keyboard
        input.close();
        return a;
    }
}