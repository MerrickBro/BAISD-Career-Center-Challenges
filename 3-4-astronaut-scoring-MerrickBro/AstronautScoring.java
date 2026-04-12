import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class AstronautScoring {

    public static void main(String[] args) {
        // Variables for the astronauts.
        String name1;
        String name2;
        String name3;

        // Variables for the places.
        String place1;
        String place2;
        String place3;

        // Variables for the scores.
        int score1;
        int score2;
        int score3;

        // Create a Scanner object for keyboard input.
        Scanner input = new Scanner(System.in);

        // Display introduction message.
        System.out.println("We need to figure out who is going to captain the ship and the best way to do that is through scoring. Please input astronaut names and scores as asked.\n");

        // Get the first astronaut's information.
        System.out.println("Who is the first astronaut?");
        name1 = input.nextLine();
        System.out.println("What is their score?");
        score1 = input.nextInt();
        input.nextLine();

        // Get the second astronaut's information.
        System.out.println("Who is the second astronaut?");
        name2 = input.nextLine();
        System.out.println("What is their score?");
        score2 = input.nextInt();
        input.nextLine();

        // Get the third astronaut's data.
        System.out.println("Who is the third astronaut?");
        name3 = input.nextLine();
        System.out.println("What is their score?");
        score3 = input.nextInt();
        input.nextLine();

        // Close the keyboard scanner
        input.close();

        // Determine the first place astronaut.
        if (score1 > score2 && score1 > score3) {
            place1 = name1;
        } else if (score2 > score1 && score2 > score3) {
            place1 = name2;
        } else {
            place1 = name3;
        }

        // Determine the second place astronaut.
        if ((score1 < score2 && score1 > score3) || (score1 > score2 && score1 < score3)) {
            place2 = name1;
        } else if ((score2 < score1 && score2 > score3) || (score2 > score1 && score2 < score3)) {
            place2 = name2;
        } else {
            place2 = name3;
        }

        // Determine the third place astronaut.
        if (score1 < score2 && score1 < score3) {
            place3 = name1;
        } else if (score2 < score1 && score2 < score3) {
            place3 = name2;
        } else {
            place3 = name3;
        }

        // Display the results.
        System.out.println("\nFirst place: " + place1);
        System.out.println("Second place: " + place2);
        System.out.println("Third place: " + place3 + "\n");

        // Close the application.
        System.exit(0);
    }
}