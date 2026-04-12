import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class LetterCounter {

    public static void main(String[] args) {
        // Create your variables and keyboard scanner.
        Scanner input = new Scanner(System.in);
        String name;
        char letter;
        int letterAmount = 0;

        // Get a name from the user.
        System.out.println("Please enter the name of the astronaut.");
        name = input.nextLine();

        // Get the uppercase equivalent of the name.
        name = name.toUpperCase();

        // Get the letter to count.
        System.out.println("Please enter the letter you want counted.");
        letter = input.nextLine().toUpperCase().charAt(0);

        // Close the keyboard
        input.close();

        // Count the number of times the letter appears in the string using a loop.
        for(int j = 0; j < name.length(); j++) {
            if (name.charAt(j) == letter) {
                letterAmount++;
            }
        }

        // Format and display the count.
        System.out.println("The letter " + letter + " appears " + letterAmount + " time(s) in " + name + ".");

        // Exit the program.
        System.exit(0);
    }
}
