import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class FuelMixer {
    public static void main(String[] args) {
        // Named constant (hint: final) for the
            // Constant?

        // Variables for the adjusted mixture.
        double LOX;
        double fuel;
        double RP1;

        // Create a Scanner object for keyboard input.
        Scanner input = new Scanner(System.in);

        // Get the amount of fuel being used.
        System.out.println("How many kilograms of fuel are needed for the test?");
        fuel = input.nextDouble();

        // Close the keyboard scanner
        input.close();

        // Calculate how much oxidizer is required for that much fuel.
        LOX = fuel * 2.56;

        // Calculate the total propellant weight
        RP1 = LOX + fuel;

        // Display the outputs.
        System.out.println("You need " + LOX + " kilograms of oxidizer for " + fuel + " kilograms of fuel.");
        System.out.println("The total wight of RP-1 required is " + RP1 + " kilograms.");

        // Close the program
        System.exit(0);
    }
}

// Learned everything from the last one. but now there's a constant