import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class StarFieldGenerator {
   public static void main(String[] args)
   {
      // Variable for input and keyboard scanner
      Scanner input = new Scanner(System.in);
      int size = 0;
      String fieldRow = "";

      // Get an integer from the user.
      
      // Validate the input using a loop.
      for (int i = 0; i < 1;) {
         System.out.println("How big do you want the star field to be? (1-15)");
         size = input.nextInt();
         input.nextLine();
         if (size >= 1 && size <= 15) {
            i = 1;
         } else {
            System.out.println("Sorry, that's an invalid number.");
         }
         //size >= 1 && size <= 15 ? i = 1 : System.out.println("Sorry, that's an invalid number.");
      }

      // Close the keyboard
      input.close();

      // Display the square made of Xs using two loops.
      for (int i = 0; i < size; i++) {
         fieldRow = fieldRow + "X ";
      }
      for (int i = 0; i < size; i++) {
         System.out.println(fieldRow);
      }
   }
}