// Create a LanderSpacecraft class that is a subclass of RoboticSpacecraft
public class LanderSpacecraft extends RoboticSpacecraft {
    // Create a String attribute for landingGearType
    String landingGearType;
    // Create a String attribute for scientificPayload
    String scientificPayload;

    // Create a LanderSpacecraft constructor with the following parameters:
    public LanderSpacecraft(String name, String launchDate, String instruments, String powerSource, String landingGearType, String scientificPayload) {
        super(name, launchDate, instruments, powerSource);
        // String landingGearType
        this.landingGearType = landingGearType;
        // String scientificPayload
        this.scientificPayload = scientificPayload;
    }

    // Create a String returning method named landOnSurface.
    public String landOnSurface() {
        // Return: "Landing with [landingGearType] landing gear"
        return "Landing with " + landingGearType + " landing gear";
    }

    // Create a String returning method named conductScientificExperiments.
    // Return: "Conducting scientific experiments: [scientificPayload]"
    public String conductScientificExperiments() {
        return "Conducting scientific experiments: " + scientificPayload;
    }
}