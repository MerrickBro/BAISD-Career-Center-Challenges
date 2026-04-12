// Create a CrewedLanderSpacecraft class that is a sub class of LanderSpacecraft
public class CrewedLanderSpacecraft extends LanderSpacecraft {
    // Create int attribute for numAstronauts
    int numAstronauts;

    // Create a CrewedLanderSpacecraft constructor with the following parameters:
    public CrewedLanderSpacecraft(String name, String launchDate, String instruments, String powerSource, String landingGearType, String scientificPayload, int numAstronauts) {
        super(name, launchDate, instruments, powerSource, landingGearType, scientificPayload);
        // int numAstronauts
        this.numAstronauts = numAstronauts;
    }

    // Create a String returning method named manageCrewedMission with no arguments.
        // Return: "Managing crewed mission with [numAstronauts] astronauts"
    public String manageCrewedMission() {
        return "Managing crewed mission with " + numAstronauts + " astronauts";
    }
}