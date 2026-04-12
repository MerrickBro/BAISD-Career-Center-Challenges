import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class ConversionProgram {
    /******************************************************
    * The menu method displays the menu with four options *
    * and is used to select which other method should be  *
    * called next or if the program should close.         *
    *******************************************************/
    public static void menu(Scanner input, int meters) {
        System.out.println("\n> 1. Convert to kilometers\n> 2. Convert to inches\n> 3. Convert to feet\n> 4. Quit the program\n");
        // Process the user's selection. A switch is probably easiest.
        switch (input.nextInt()) {
            case 1 -> {
                // What to do if 1 is selected
                System.out.println(meters + " meters is " + calcKilometers(meters) + " kilometers");
                menu(input, meters);
            }
            case 2 -> {
                // What to do if 2 is selected
                System.out.println(meters + " meters is " + calcInches(meters) + " inches");
                menu(input, meters);
            }
            case 3 -> {
                // What to do if 3 is selected
                System.out.println(meters + " meters is " + calcFeet(meters) + " feet");
                menu(input, meters);
            }
            case 4 -> {
                // What to do if 4 is selected
                System.out.println("-- Bye, have a great time! --");
                input.close();
                System.exit(0);
            }
            default -> {
                System.out.println("- Invalid input, retry. -");
                menu(input, meters);
            }
        }
    }
    /*
    The calcKilometers method returns the kilometers that
    are equivalent to a specified number of meters entered.
    */
    public static double calcKilometers(int meters) {
        return meters * 0.001;
    }

    /*
    The calcInches method returns the inches that
    are equivalent to a specified number of meters.
    */
    public static double calcInches(int meters) {
        return meters * 39.37;
    }

    /*
    The calcFeet method returns the feet that
    are equivalent to a specified number of meters.
    */
    public static double calcFeet(int meters) {
        return meters * 3.281;
    }

    public static void main(String[] args) {
        // Variables and scanner
        Scanner input = new Scanner(System.in);
        int meters;
        
        // Get a distance from the user.
        System.out.println("> Enter a distance in meters:");
        meters = input.nextInt();
        // Display the menu and process the user's selection until 4 is selected.
        menu(input, meters);
    }
}