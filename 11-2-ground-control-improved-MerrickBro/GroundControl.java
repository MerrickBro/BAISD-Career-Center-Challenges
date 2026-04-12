import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class GroundControl {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ask: "Enter the name of the astronaut: " and get the input.
        System.out.print("Enter the name of the astronaut: ");
        String name = input.nextLine();

        // Create Astronaut object
        Astronaut astronaut = new Astronaut(name);

        // Display: "Astronaut [name] is ready for tasks."
        System.out.println("Astronaut " + astronaut.getName() + " is ready for tasks.");

        // Loop until "done" is entered.
        while (true) {
            // Ask: "Enter a task for [name] or 'done' to finish: " and get the input.
            System.out.print("\nEnter a task for " + astronaut.getName() + " or 'done' to finish: ");
            String task = input.nextLine();

            // If it's anything but "done".
            if (!task.equalsIgnoreCase("done")) {
                try {
                // Give this a shot:
                    // Have the astronaut perform the task.
                    astronaut.performTask(task);
                    // Display: "Task '[task]' added."
                    System.out.println("Task '" + task + "' added.");
                } catch (IllegalArgumentException e) {
                // If it doesn't work
                    // Display: "Error: [exception message]"
                    System.out.println("Error: " + e.getMessage());
                }
            } else {
                break;
            }
        }

        // Display: "\nAstronaut [name] Results:"
        System.out.println("\nAstronaut " + astronaut.getName() + " Results:");
        // Display: "[results]"
        System.out.println(astronaut.getResults());

        input.close();
    }
}