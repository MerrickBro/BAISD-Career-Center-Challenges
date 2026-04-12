import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
@SuppressWarnings({ "unused", "ConvertToTryWithResources" })

public class TrackerPanel {
    // Create a static method named fileOpener that has a string parameter for the filename and throws a FileNotFoundException.
    String fileOpener(String dir) throws FileNotFoundException {
        // Create a Scanner object that accepts the File object as an argument.
        Scanner file = new Scanner(new File(dir));
        
        // Create a double array for average steps in each month (12 months).
        double[] avgSteps = new double[12];

        // Create an int array for the number of days in each month (e.g., 31 for January, 28 for February, etc.).
        int[] monthDays = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        // Create an int variable to track the current month number.
        int currentMonth = 0;

        // Create an int to hold the total steps for the current month.
        double currentMonthSteps = 0;

        // Create an int to count the number of days in the current month.
        int currentMonthDays = 0;

        // Create an int to count the amount of days read
        int currentDays = 0;

        // Loop through the file using the Scanner object:
        for (int i = 0; i < avgSteps.length; i++) {
            for (int j = 0; j < monthDays[i]; j++) {
                currentMonthSteps += Integer.parseInt(file.nextLine());
                currentDays++;
            }
            avgSteps[i] = currentMonthSteps / monthDays[i];
            currentMonthSteps = 0;
        }
            // Get the current line.
            // Convert the line (a string) to an integer representing the number of steps.
            // Add the steps to the total steps for the current month.
            // Increment the day count for the current month.

            // If the day count reaches the number of days in the current month:
                // Calculate the average steps for the current month.
                // Store the calculated average in the double array.
                // Reset the total steps and day count for the next month.
                // Move to the next month by incrementing the month number.

        // Create a string variable to hold the output.
        String output = "";

        // Create a string array for the names of the months (e.g., "January", "February", etc.).
        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};

        // Loop through the months and append the output string with:
        for (int i = 0; i < avgSteps.length; i++) {
            // "Average steps for [Month Name]: [Average Steps]".
            output += "\nAverage steps for " + months[i] + ": " + String.format("%.2f", avgSteps[i]);
        }
        
        // Return the final output string.
        file.close();
        return output;
    }
    public static void main(String[] args) throws FileNotFoundException {
        TrackerPanel tp = new TrackerPanel();
        // Call the fileOpener method with "steps.txt" and print the result to the console.
        System.out.println(tp.fileOpener("steps.txt"));
        // Close the program.
        System.exit(0);
    }
}

// https://chatgpt.com/share/68ed6a29-14f0-8009-a5ae-edc86f55c121