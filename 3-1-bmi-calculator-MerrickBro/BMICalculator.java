import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class BMICalculator {
    public static void main(String[] args) {
        // Variables
        double bmi;
        int height;
        int weight;
        // Create a Scanner object for keyboard input.
        Scanner input = new Scanner(System.in);
        // Tell the user what the program will do.
        System.out.println("This program will calculate an astronaut's BMI.");
        // Get the astronaut's weight.
        System.out.println("Enter the astronaut's weight, in pounds:");
        weight = input.nextInt();
        // Get the astronaut's height.
        System.out.println("Enter the astronaut's height, in inches:");
        height = input.nextInt();
        // Close the keyboard scanner out.
        input.close();
        // Calculate the astronaut's body mass index.
        bmi = weight * 703/(height * height);
        // Display the astronaut's BMI to two decimal places. (Hint, use printf())
        System.out.println("The astronaut's BMI is " + bmi);
        // Determine whether the astronaut is underweight, overweight, or has optimal weight and output.
        if (bmi < 18.5) {
        System.out.println("The astronaut is underweight.");
        } else if (bmi > 25) {
        System.out.println("The astronaut is overweight.");
        } else {
        System.out.println("Astronaut is all good, nice.");
        } 
        // Close the program
        System.exit(0);
    }
}