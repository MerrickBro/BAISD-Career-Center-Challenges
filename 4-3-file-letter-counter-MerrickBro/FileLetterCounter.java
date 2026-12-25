import java.io.*;
import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class FileLetterCounter {

    public static void main(String[] args) throws FileNotFoundException, java.io.IOException {
        // Variables and keyboard scanner.
        Scanner input = new Scanner(System.in);
        String astronautName;
        char letter;
        int letterAmount = 0;
        String fileName;

        // Get the file name from the user.
        System.out.println("Please enter the name of the file. (file.txt)");
        fileName = input.nextLine().toLowerCase();
       
        // Get the letter to count.
        System.out.println("Please enter the letter you want counted.");
        letter = input.nextLine().toUpperCase().charAt(0);

        // Open the file. We suggest FileReader and BufferedReader.
        File selectedFile = new File(fileName);
        Scanner openedFile = new Scanner(selectedFile);

        // Read the first line from the file.
        astronautName = openedFile.nextLine();

        // Process the entire file using a loop to check each line.
//         for(int i = 0; i < 1; i++) {
            // Get the uppercase equivalent of the line.
//            astronautName = astronautName.toUpperCase();
            // Use a second loop to check each character.
            for(int j = 0; j < astronautName.length(); j++) {
                // Check to see if the current letter matches the desired letter.
                if (Character.toUpperCase(astronautName.charAt(j)) == letter) {
                    // Add one to the counter if it does.
                    letterAmount++;
                }
            }
            // Read the next line.
//        }
        
        // Close the file.
        

        // Format and display the count.
        System.out.println(
            "The letter " + letter + 
            " appears " + letterAmount + 
            " time(s) in the name: " + astronautName);
        
        // Exit the program.
        input.close();
        openedFile.close();
        System.exit(0);
    }
}

