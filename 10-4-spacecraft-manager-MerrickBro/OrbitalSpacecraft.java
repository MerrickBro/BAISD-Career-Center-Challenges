// Create a class named OrbitalSpacecraft that is a sub class of RoboticSpacecraft
public class OrbitalSpacecraft extends RoboticSpacecraft {
    // Create a String attribute for orbitType
    String orbitType;
    // Create an int attribute for altitude
    int altitude;

    // Create a constructor for OrbitalSpacecraft that has the following parameters:
    public OrbitalSpacecraft(String name, String launchDate, String instruments, String powerSource, String orbitType, int altitude) {
        super(name, launchDate, instruments, powerSource);
        // String orbitType
        this.orbitType = orbitType;
        // int altitude
        this.altitude = altitude;
    }
    
    // Create a String returning method named performOrbitalManeuvers 
        // Return: "Performing orbital maneuvers in [orbitType] orbit at [altitude] km altitude"
    public String performOrbitalManeuvers() {
        return "Performing orbital maneuvers in " + this.orbitType + " orbit at " + this.altitude + " km altitude";
    }
}