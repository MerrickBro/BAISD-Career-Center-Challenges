import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class TimeCalculator {
    public static void main(String[] args) {
        // Create ints for seconds, minutes, hours, and days. Initialize them all to 0.
        int seconds;
        int minutes;
        int hours;
        int days;
        // Create a string for input.
        String numInput;
        // Create a scanner.
        Scanner input = new Scanner(System.in);
        // Ask, "Enter the number of seconds for this burn."
        System.out.println("Enter the number of seconds for this burn. Or you may switch modes by typing: `min`,`hour`, or `day`");
        // Read the user input to the variable "numInput".
        numInput = input.nextLine();
        // I'm improvising, switching modes...
        // String mode variables
        String minuteMode = "min";
        String hourMode = "hour";
        String dayMode = "day";
        // Calculating seconds depending on what mode is selected.
        if (numInput.equals(minuteMode)) {
            System.out.println("Enter the number of minutes.");
            numInput = input.nextLine();
            minutes = Integer.parseInt(numInput);
            seconds = minutes * 60;
        } else if (numInput.equals(hourMode)) {
            System.out.println("Enter the number of hours.");
            numInput = input.nextLine();
            hours = Integer.parseInt(numInput);
            seconds = hours * 3600;
        } else if (numInput.equals(dayMode)) {
            System.out.println("Enter the number of days.");
            numInput = input.nextLine();
            days = Integer.parseInt(numInput);
            seconds = days * 86400;
        } else {
            // Just parse input.
            seconds = Integer.parseInt(numInput);
        }
        // Close keyboard input.
        input.close();
        // Do the math for days.
        days = seconds/86400;
        // Do the math for hours.
        hours = seconds/3600;
        // Do the math for minutes.
        minutes = seconds/60;
        // Output the answer as described.
        System.out.println("Burn for " + days + " day(s), " + hours + " hour(s), " + minutes + " minute(s), " + seconds + " second(s).");
        // Exit the applicaton.
        System.exit(0);
    }
}

// I searched how to parse variables, and how to get a true or false from strings using .equals().
// This was a pleasure to make