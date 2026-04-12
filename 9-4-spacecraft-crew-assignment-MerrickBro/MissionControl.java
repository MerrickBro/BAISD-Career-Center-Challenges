
// Bruh I forgot to push from my CC laptop..
import java.util.Scanner;

@SuppressWarnings("ConvertToTryWithResources")

public class MissionControl {

    public static void main(String[] args) {
        // Scanner and variables as needed.
        Scanner input = new Scanner(System.in);
        String firstName;
        String lastName;
        String skillsRaw;
        String[] skills;

        String craftName;
        int craftCapacity;

        // ===== GET INFORMATION ABOUT THE ASTRONAUTS =====
        // Ask: "Enter the number of astronauts: " and get input.
        System.out.print("Enter the number of astronauts: ");
        // Create empty astronauts array with as many elements as entered.
        Astronaut[] astronauts = new Astronaut[input.nextInt()];
        input.nextLine();

        // Use a loop based on the number of astronauts to:
        for (int i = 0; i < astronauts.length; i++) {
            // Display: "Astronaut [number]:"
            System.out.println("\nAstronaut " + (i + 1) + ":");
            // Ask: "Enter first name: " and get the input.
            System.out.print("Enter first name: ");
            firstName = input.nextLine();
            // Ask: "Enter last name: " and get the input.
            System.out.print("Enter last name: ");
            lastName = input.nextLine();
            // Ask: "Enter skills (comma-separated): " and get the input.
            System.out.print("Enter skills (comma-separated): ");
            skillsRaw = input.nextLine();

            /*
             * Break the skills into a string array separated
             * at the commas with whitespace trimmed.
             */
            skills = skillsRaw.split(",");
            for (int j = 0; j < skills.length; j++) {
                skills[j] = skills[j].trim();
            }

            /*
             * For the current numbered astronaut from the astronauts array
             * create a new astronaut object with first, last, and skills.
             */
            astronauts[i] = new Astronaut(firstName, lastName, skills);
        }

        // ===== GET INFORMATION ABOUT THE SPACECRAFT =====
        // Ask: "\nEnter the number of spacecraft: " and get the input.
        System.out.print("\nEnter the number of spacecraft: ");
        // Create empty spacecraft array with as many elements as entered.
        Spacecraft[] spacecrafts = new Spacecraft[input.nextInt()];
        input.nextLine();

        // Use a loop based on number of spacecraft to:
        for (int i = 0; i < spacecrafts.length; i++) {
            // Display: "Spacecraft [number]:"
            System.err.println("\nSpacecraft " + (i + 1) + ":");
            // Ask: "Enter spacecraft name: " and get the input.
            System.out.print("Enter spacecraft name: ");
            craftName = input.nextLine();
            // Ask: "Enter spacecraft capacity: " and get the input.
            System.out.print("Enter spacecraft capacity: ");
            craftCapacity = input.nextInt();
            input.nextLine();

            /*
             * For the current numbered spacecraft from the spacecraft array
             * create a new spacecraft object with the name and capacity.
             */
            spacecrafts[i] = new Spacecraft(craftName, craftCapacity);
        }

        // ===== ASSIGN ASTRONAUT OBJECTS TO SPACECRAFT OBJECTS =====
        // Create an index to count through the astronaut array.
        int astronautIndex = 0;

        // Use a loop to step through each spacecraft in the spacecraft array.
        for (int i = 0; i < spacecrafts.length; i++) {

            // Display: "Assigning to [spacecraft name]:"
            System.out.println("\nAssigning to " + spacecrafts[i].getName() + ":");

            // Use a loop to independently step through the astronauts in the astronaut
            // array.
            while (astronautIndex < astronauts.length) {

                // If an astronaut can be assigned to this craft.
                if (spacecrafts[i].currentCrewCount < spacecrafts[i].getCapacity()) {

                    // Display: "- [astronaut name] assigned to [spacecraft name]"
                    System.out.println("- " + astronauts[astronautIndex].getFullName()
                            + " assigned to " + spacecrafts[i].getName());

                    spacecrafts[i].assignAstronauts(astronauts[astronautIndex]);

                    // Add one to the astronaut index.
                    astronautIndex++;

                } else {
                    // Otherwise.
                    // Display: "This craft is full. Moving on."
                    System.out.println("This craft is full. Moving on.");

                    // break the loop.
                    break;
                }
            }
        }

        // ===== DISPLAY INFORMATION ABOUT WHICH ASTRONAUTS ARE ON WHICH CRAFT =====
        // Display: "\nAssigned Crew Members:"
        System.out.println("\nAssigned Crew Members:");

        // Use a loop to step through each spacecraft in the spacecraft array.
        for (int i = 0; i < spacecrafts.length; i++) {

            // Display: "[spacecraft name]:"
            System.out.println(spacecrafts[i].getName() + ":");

            // Use a loop based on the capacity of the current spacecraft.
            for (int j = 0; j < spacecrafts[i].getCapacity(); j++) {

                // Create a new astronaut object based on the current assigned astronaut.
                Astronaut a = spacecrafts[i].getAssignedAstronauts()[j];

                // If the astronaut is not null:
                if (a != null) {

                    // Display: "- [astronaut name] ([astronaut ID])"
                    System.out.println("- " + a.getFullName() + " (" + a.getAstronautID() + ")");

                    // Display: " Skills: [skill 1], [skill 2], [skill 3]"
                    System.out.print("  Skills: ");

                    String[] skillList = a.getSkills();
                    for (int k = 0; k < skillList.length; k++) {
                        System.out.print(skillList[k]);
                        if (k < skillList.length - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.println();
                }
            }

            // Make a gap line.
            System.out.println();
        }

        input.close();
        System.exit(0);
    }

    /*
     * Create a static boolean returning method named canAssign that
     * accepts an astronaut object and a spacecraft object as parameters.
     */
    public static boolean canAssign(Astronaut a, Spacecraft sc) {

        /*
         * Create a temporary astronaut array to get the list of astronauts
         * that are currently assigned to this spacecraft.
         */
        Astronaut[] assigned = sc.getAssignedAstronauts();

        // Use a for loop to step through all of the assigned astronauts.
        for (int i = 0; i < assigned.length; i++) {

            // If one of the elements in the assigned astronauts array is null
            if (assigned[i] == null) {
                // Return true
                return true;
            }
        }

        // Otherwise
        // Return false
        return false;
    }

}
