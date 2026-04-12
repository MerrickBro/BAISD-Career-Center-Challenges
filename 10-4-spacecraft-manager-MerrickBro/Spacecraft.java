// Create a Spacecraft class
public class Spacecraft {
    // Create a String attribute for name
    String name;
    // Create a String attribute for launchDate
    String launchDate;
    // Create a String attribute for missionStatus
    String missionStatus;


    // Create a constructor for spacecraft with the following parameters.
    public Spacecraft(String name, String launchDate) {
        // String name
        this.name = name;
        // String launchDate
        this.launchDate = launchDate;
        // Assign "Not Launched" to the attribute missionStatus
        this.missionStatus = "Not Launched";
    }

    // Create a void returning method named setMissionStatus that accepts a String for status
        // Assign the local status to the attribute missionStatus
    public void setMissionStatus(String status) {
        this.missionStatus = status;
    }

    // Create a String returning method named getMissionStatus with no arguments
        // Return the mission status attribute
    public String getMissionStatus() {
        return this.missionStatus;
    }

    // Extra methods so those attributes are "used"
    public String getName() {
        return this.name;
    }
    public String getLaunchDate() {
        return this.launchDate;
    }
}