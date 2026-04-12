import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class LandCompare {
    public static void main(String[] args) {
        // Variables and scanner
        Scanner input = new Scanner(System.in);
        double width;
        double length;

        // Get the dimensions of tract 1 with these messages:
        // "TRACT 1:"
        System.out.println("------------\nTRACT 1:");
        // "Enter the length of Tract 1: "
        System.out.println("Enter the length of Tract 1: ");
        length = input.nextDouble();
        input.nextLine();
        // "Enter the width of Tract 1: "
        System.out.println("Enter the width of Tract 1: ");
        width = input.nextDouble();
        input.nextLine();
        // Create a LandTract object for tract 1.
        LandTract tract1 = new LandTract(width, length);
        
        
        // Get the dimensions of tract 2 with the same messages,
        // but with 2 instead of 1 for each message.
        System.out.println("------------\nTRACT 2:");
        // "Enter the length of Tract 2: "
        System.out.println("Enter the length of Tract 2: ");
        length = input.nextDouble();
        input.nextLine();
        // "Enter the width of Tract 2: "
        System.out.println("Enter the width of Tract 2: ");
        width = input.nextDouble();
        input.nextLine();
        // Create a LandTract object for tract 2.
        LandTract tract2 = new LandTract(width, length);

        // Display the land tract data with these messages:
        // "\nTRACT 1:"
        System.out.println("\nTRACT 1:");
        // tract1 object using the toString method
        System.out.println(tract1);
        // "TRACT 2:"
        System.out.println("\nTRACT 2:");
        // tract2 object using the toString method
        System.out.println(tract2);

        // Determine whether the two tracts are equal,
        // and display the appropriate message as necessary
        if (tract1.equals(tract2)) {
            // "The tracts are the same size."
            System.out.println("\nThe tracts are the same size.");
        } else {
            // "The tracts are NOT the same size."
            System.out.println("\nThe tracts are NOT the same size.");

        }

        input.close();
    }
}
