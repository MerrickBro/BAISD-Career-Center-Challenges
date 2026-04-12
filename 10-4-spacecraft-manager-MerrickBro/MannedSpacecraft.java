// Create a MannedSpacecraft class that is a subclass of Spacecraft
public class MannedSpacecraft extends Spacecraft {
    // Create an integer attribute for numAstronauts
    int numAstronauts;
    // Create a String array attribute for astronautRoles
    String[] astronautRoles;
    // Create an integer attribute for roleCount
    int roleCount;

    // Create a MannedSpacecraft constructor with the following parameters:
    public MannedSpacecraft(String name, String launchDate, int numAstronauts) {
        super(name, launchDate);
        // int numAstronauts
        this.numAstronauts = numAstronauts;
        this.astronautRoles = new String[numAstronauts];
        roleCount = 0;
    }

    // Create a String returning method named assignAstronautRole that accepts role as a String
    public String assignAstronautRole(String role) {
        // if the role count is smaller than the number of astronauts
        if (roleCount < numAstronauts) {
            // Assign the current numbered astronaut role to the role passed in.
            this.astronautRoles[roleCount] = role;
            // Add one to roll count.
            roleCount++;
            // Return: "Role assigned for [role]. Remaining roles: [roles left]."
            return "Role assigned for " + role + ". Remaining roles: " + (numAstronauts - roleCount) + ".";
            // Otherwise
        } else {
            // Return: "No more roles can be assigned."
            return "No more roles can be assigned.";
        }
    }

    // Create a String returning method named performAstronautActivities
    public String performAstronautActivities() {
        // Use a loop to step through the roles.
        for (String astronautRole : astronautRoles) {
            return astronautRole;
        }
        // As a backup, return: "None"
        return "None";
    }
}