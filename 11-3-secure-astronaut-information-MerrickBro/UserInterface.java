// Import java io and scanner
import java.io.*;
import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args) {
        // Choice Variable
        int choice = 0;

        // Scanner
        Scanner input = new Scanner(System.in);
       
        while (choice != 3) { // Loop for menu with some way to get out of it.
            // Display: "Select an option:"
            System.out.println("\nSelect an option:");
            // "1. Create Astronaut Information"
            System.out.println("1. Create Astronaut Information");
            // "2. Read Astronaut Information"
            System.out.println("2. Read Astronaut Information");
            // "3. Exit"
            System.out.println("3. Exit\n");
            // Get input
            choice = input.nextInt();
            switch (choice) {
                case 1: // The user selected 1
                    // Ask: "Enter the filename (without extension): "
                    System.out.print("Enter the filename (without extension): ");
                    // Get the filename
                    String filename = input.next();
                    input.nextLine();
                    // Create an astronaut using the createAstronaut method and pass the scanner.
                    Astronaut astronaut = Astronaut.createAstronaut(input);
                    try { // Try to save the file.
                        astronaut.saveToFile(filename);
                        // Display: "Astronaut information saved to [filename]" if successful."
                        System.out.println("\nAstronaut information saved to " + filename);
                    } catch (IOException e) { // If there's a problem with the IO
                        // Display: "Error: [exceptionMessage]"
                        System.out.println("\nError: " + e.getMessage());
                    }
                    break;
                case 2: // The user selected 2
                    // Ask: "Enter the filename to read: "
                    System.out.print("\nEnter the filename to read: ");
                    // Get the filename
                    filename = input.next();
                    input.nextLine();
                    // Try to open the file.
                    try {
                        Astronaut loadedAstronaut = Astronaut.loadFromFile(filename);
                        // If successful, display the info from getAstronautInfo
                        System.out.println(loadedAstronaut.getAstronautInfo());
                    } catch (IOException | ClassNotFoundException e) { // If there's a problem with the IO or the class isn't found
                        // Display: "Error: [exceptionMessage]""
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3: // The user selected 3
                    // Display: "Exiting the program."
                    System.out.println("\nExiting the program.\n");
                    // Gracefully close the program.
                    System.exit(0);
                default: // User can't follow simple instructions
                    // Display: "Invalid choice. Please select a valid option."
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }
    }
}
