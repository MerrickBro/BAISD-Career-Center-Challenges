import java.util.Scanner;
public class TimeCalculator {
    public static void main(String[] args) {
        // Create ints for seconds, minutes, hours, and days. Initialize them all to 0.
        int seconds = 0;
        int minutes = 0;
        int hours = 0;
        int days = 0;
        // Create a string for input.
        String numinput;
        // Create a scanner.
        Scanner input = new Scanner(System.in);
        // Ask, "Enter the number of seconds for this burn."
        System.out.println("Enter the number of seconds for this burn. Or you may switch modes by typing: `min`,`hour`, or `day`");
        // Read the user input to the variable "numinput".
        numinput = input.nextLine();
        // I'm improvising, switching modes...
        // String mode variables
        String minutemode = "min";
        String hourmode = "hour";
        String daymode = "day";
        // Calculating seconds depending on what mode is selected.
        if (numinput.equals(minutemode)) {
            System.out.println("Enter the number of minutes.");
            numinput = input.nextLine();
            minutes = Integer.parseInt(numinput);
            seconds = minutes * 60;
        } else if (numinput.equals(hourmode)) {
            System.out.println("Enter the number of hours.");
            numinput = input.nextLine();
            hours = Integer.parseInt(numinput);
            seconds = hours * 3600;
        } else if (numinput.equals(daymode)) {
            System.out.println("Enter the number of days.");
            numinput = input.nextLine();
            days = Integer.parseInt(numinput);
            seconds = days * 86400;
        } else {
            // Just parse input.
            seconds = Integer.parseInt(numinput);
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