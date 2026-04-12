import java.util.Scanner;
@SuppressWarnings("unused")

public class EmployeeManager {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        // Create the following variables:
        // A String for commander name.
        String name;
        // A String for commander id.
        String id;
        // A double for commander salary
        double salary;
        // A string for commander missionName
        String missionName;
        // A string for commander missionRole
        String missionRole;
        // A String for commander specialty
        String specialty;
        // A String for control staff name.
        String staffName;
        // A String for control staff id.
        String staffID;
        // A double for control staff salary.
        double staffSalary;
        // A String for control staff role.
        String staffRole;

        // Create a scanner.
        Scanner input = new Scanner(System.in);

        // Commander
        // Ask: "Enter the commander's name" and get the input.
        System.out.print("Enter the commander's name: ");
        name = input.nextLine();
        // Ask: "Enter the commander's ID" and get the input.
        System.out.print("Enter the commander's ID: ");
        id = input.nextLine();
        // Ask: "Enter the commander's salary" and get the input.
        System.out.print("Enter the commander's salary: ");
        salary = input.nextDouble();
        input.nextLine();
        // Ask: "Enter the commander's mission name" and get the input.
        System.out.print("Enter the commander's mission name: ");
        missionName = input.nextLine();
        // Ask: "Enter the commander's mission role" and get the input.
        System.out.print("Enter the commander's mission role: ");
        missionRole = input.nextLine();
        // Ask: "Enter the commander's command specialty" and get the input.
        System.out.print("Enter the commander's command specialty: ");
        specialty = input.nextLine();
        // Create a commander object with the name, id, salary, missionName,
        // missionRole, and commandSpecialty.
        Commander commander = new Commander(name, id, salary, missionName, missionRole, specialty);
        // Create another commander object with no arguments to verify the no-args work.
        Commander commander2 = new Commander();

        // Mission Control Staff
        // Ask: "Enter the controller's name" and get the input.
        System.out.print("Enter the controller's name: ");
        staffName = input.nextLine();
        // Ask: "Enter the controller's ID" and get the input.
        System.out.print("Enter the controller's ID: ");
        staffID = input.nextLine();
        // Ask: "Enter the controller's salary" and get the input.
        System.out.print("Enter the controller's salary: ");
        staffSalary = input.nextDouble();input.nextLine();
        // Ask: "Enter the controller's role" and get the input.
        System.out.print("Enter the controller's role: ");
        staffRole = input.nextLine();
        // Create an controller object with the name, id, salary, and role.
        MissionControlStaff controller = new MissionControlStaff(staffName, staffID, staffSalary, staffRole);

        // Create another controller object with no arguments to verify the no-args work.
        MissionControlStaff controller2 = new MissionControlStaff();

        // Display the commander's data as follows:
        // "Name: [name]"
        System.out.println("Name: " + commander.getName());
        // "ID: [ID]"
        System.out.println("ID: " + commander.getID());
        // "Salary: [salary]"
        System.out.println("Salary: " + commander.getSalary());
        // "Mission Name: [missionName]"
        System.out.println("Mission Name: " + commander.getMissionName());
        // "Mission Role: [missionRole]"
        System.out.println("Mission Role: " + commander.getMissionRole());
        // "Command Specialty: [commandSpecialty]"
        System.out.println("Command Specialty: " + commander.getCommandSpecialty());

        // Display the controller's data as follows:
        // "Name: [name]"
        System.out.println("Name: " + controller.getName());
        // "ID: [ID]"
        System.out.println("ID: " + controller.getID());
        // "Salary: [salary]"
        System.out.println("Salary: " + controller.getSalary());
        // "Role: [role]"
        System.out.println("Role: " + controller.getRole());
        // Close the scanner.
        input.close();
    }
}