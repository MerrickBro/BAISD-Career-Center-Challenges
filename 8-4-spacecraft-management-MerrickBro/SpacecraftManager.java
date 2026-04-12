import java.util.Scanner;
@SuppressWarnings("unused")

public class SpacecraftManager {
    public static void main(String[] args) {
        // Create a Spacecraft array to hold 10 craft and your scanner
        Scanner input = new Scanner(System.in);
        Spacecraft[] spacecrafts = new Spacecraft[10];

        // Display "Welcome to the Spacecraft Management System!"
        System.out.println("------------------------------------\nWelcome to the Spacecraft Management System!\n------------------------------------");

        // Variables for choice and count of which craft we're on.
        int choice;
        int craftAmount = 0;
        int craftNum;
        String name;
        double capacity;

        // Loop to display the menu: (I would recommend a do while loop)
        do { 
            System.out.println("\nMenu:\n1. Create a new spacecraft\n2. Refuel a spacecraft\n3. Launch a spacecraft\n4. Check fuel level\n5. Quit\n\nEnter your choice (1-5): ");
            choice = input.nextInt();input.nextLine();

            // Use a switch statement with the choice as a selector
            switch (choice) {
                // Get the choice
                case 1 -> {
                    // Case 1
                    if (craftAmount < 10) {
                        // If there aren't already 10 crafts display:
                        // "Enter spacecraft name: ");
                        System.out.println("Enter spacecraft name:");
                        // Get the input
                        name = input.nextLine();
                        // "Enter fuel capacity (in liters): ");
                        System.out.println("Enter fuel capacity (in liters):");
                        // Get the input
                        capacity = input.nextDouble();input.nextLine();
                        // Create a spacecraft object with the name and capacity
                        spacecrafts[craftAmount] = new Spacecraft(name, capacity, 0);
                        // Add one to the count of craft.
                        craftNum = craftAmount;
                        craftAmount++;
                        // Display: 'New spacecraft "[name]" has been created.'    
                        System.out.println("\nNew spacecraft [-= " + spacecrafts[craftNum].getName() + " =-] has been created.");
                        
                    } else {
                        // If there already are 10 or more
                        // Display: "Maximum spacecraft capacity reached."
                        System.out.println("Maximum spacecraft capacity reached.");
                    }
                }

                case 2 -> {
                    // Case 2
                    // Display: "Select a spacecraft to refuel:"
                    System.out.println();
                    // Use a loop to display all of the spacecraft names with this format:
                    for (int i = 0; i < craftAmount; i++) {
                        // [Number]. [Name of spacecraft]
                        System.out.println(i + ". " + spacecrafts[i].getName());
                    }
                    
                    // Display: "Enter spacecraft number: "
                    System.out.println("\nEnter spacecraft number:");
                    // Get the input.
                    craftNum = input.nextInt();input.nextLine();
                    System.out.println("\n" + spacecrafts[craftNum].getName() + " selected.\n");

                    // Make sure the spacecraft selected is valid
                    if (spacecrafts[craftNum] != null) {
                        // Display: "Enter fuel amount to refuel (in liters): "
                        System.out.println("Enter fuel amount to refuel (in liters):");
                        // Get the amount
                        choice = input.nextInt();input.nextLine();
                        // Display the return from the refuel method for the selected spacecraft
                        System.out.println(spacecrafts[craftNum].refuel(choice));
                    } else {
                        // If it isn't
                        // Display: "Invalid spacecraft selection."
                        System.out.println("Invalid spacecraft selection.");
                    }
                }

                case 3 -> {
                    // Case 3
                    // Display: "Select a spacecraft to launch:"
                    System.out.println("\nSelect a spacecraft to launch:\n");
                    // Use a loop to display all of the spacecraft names with this format:
                    for (int i = 0; i < craftAmount; i++) {
                        // [Number]. [Name of spacecraft]
                        System.out.println(i + ". " + spacecrafts[i].getName());
                    }
                  
                    // Display: "Enter spacecraft number: "
                    System.out.println("\nEnter spacecraft number:");
                    // Get the input.
                    craftNum = input.nextInt();input.nextLine();
                    System.out.println("\n" + spacecrafts[craftNum].getName() + " selected.\n");
                      
                    // Make sure the spacecraft selected is valid
                    if (spacecrafts[craftNum] != null) {
                        // Display the return from the launch method for the selected spacecraft
                        System.out.println(spacecrafts[craftNum].launch());
                    } else {
                        // If it isn't
                        // Display: "Invalid spacecraft selection."
                        System.out.println("Invalid spacecraft selection.");
                    }
                }

                case 4 -> {
                    // Case 4
                    // Display: "Select a spacecraft to check fuel level:"
                    System.out.println("\nSelect a spacecraft to check fuel level:\n");

                    // Use a loop to display all of the spacecraft names with this format:
                    for (int i = 0; i < craftAmount; i++) {
                        // [Number]. [Name of spacecraft]
                        System.out.println(i + ". " + spacecrafts[i].getName());
                    }
              
                    // Display: "Enter spacecraft number: "
                    System.out.println("\nEnter spacecraft number:");
                    // Get the input.
                    craftNum = input.nextInt();input.nextLine();
                    System.out.println("\n" + spacecrafts[craftNum].getName() + " selected.\n");

                    // Make sure the spacecraft selected is valid
                    if (spacecrafts[craftNum] != null) {
                        // Display: "[Name of spacecraft] has [Fuel remaining] liters of fuel."
                        System.out.println(spacecrafts[craftNum].getName() + " has " + spacecrafts[craftNum].getFuelLevel() + " liters of fuel.");
                    } else {
                        // If it isn't
                        // Display: "Invalid spacecraft selection."
                        System.out.println("Invalid spacecraft selection.");
                    }
                }

                case 5 -> {
                    // Case 5
                    // Display: "Goodbye!"
                    System.out.println("\n------------\n  Goodbye!  \n------------\n");
                    // Close the program
                    input.close();
                    System.exit(0);
                }

                default ->
                // Default
                // Display: "Invalid choice. Please enter a number between 1 and 5."
                System.out.println("Invalid choice. Please enter a number between 1 and 5.");
               
            }
        } while (choice != 5);
    }
}