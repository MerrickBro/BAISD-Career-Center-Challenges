import java.util.Scanner;

public class EmployeeManager {
    public static void main(String[] args) {
        // Create the following variables:
        // A String for name.
        String name;
        // A String for id.
        String id;
        // A double for salary
        double salary;
        // A string for missionName
        String missionName;
        // A string for missionRole
        String missionRole;

        // Create a scanner.
        Scanner input = new Scanner(System.in);

        // Ask: "Enter the astronaut's name" and get the input.
        System.err.print("Enter the astronaut's name: ");
        name = input.nextLine();
        // Ask: "Enter the astronaut's ID" and get the input.
        System.err.print("Enter the astronaut's ID: ");
        id = input.nextLine();
        // Ask: "Enter the astronaut's salary" and get the input.
        System.err.print("Enter the astronaut's salary: ");
        salary = input.nextDouble();input.nextLine();
        // Ask: "Enter the astronaut's mission name" and get the input.
        System.err.print("Enter the astronaut's mission name: ");
        missionName = input.nextLine();
        // Ask: "Enter the astronaut's mission role" and get the input.
        System.err.print("Enter the astronaut's mission role: ");
        missionRole = input.nextLine();

        // Create an astronaut object with the name, id, salary, missionName, and missionRole.
        Astronaut astronaut = new Astronaut(name, id, salary, missionName, missionRole);
        // Create another astronaut object with no arguments to verify the no-args work.
        Astronaut anotherAstronaut = new Astronaut();

        // Display the astronaut's data as follows:
        // "Name: [name]"
        System.err.println("Name: " + astronaut.getName());
        // "ID: [ID]"
        System.err.println("ID: " + astronaut.getID());
        // "Salary: [salary]"
        System.err.println("Salary: " + astronaut.getSalary());
        // "Mission Name: [missionName]"
        System.err.println("Mission Name: " + astronaut.getMissionName());
        // "Mission Role: [missionRole]"
        System.err.println("Mission Role: " + astronaut.getMissionRole());

        // Display the other astronaut's data as follows (because why not):
        // "Name: [name]"
        System.err.println("\nName: " + anotherAstronaut.getName());
        // "ID: [ID]"
        System.err.println("ID: " + anotherAstronaut.getID());
        // "Salary: [salary]"
        System.err.println("Salary: " + anotherAstronaut.getSalary());
        // "Mission Name: [missionName]"
        System.err.println("Mission Name: " + anotherAstronaut.getMissionName());
        // "Mission Role: [missionRole]"
        System.err.println("Mission Role: " + anotherAstronaut.getMissionRole());
    }
}