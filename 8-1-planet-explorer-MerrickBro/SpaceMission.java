public class SpaceMission {
    // Instance variables for mission name (String), spacecraft model (String), sensor array (boolean), and communication system (boolean)
    String missionName;
    String craftModel;
    boolean sensorArray;
    boolean commSystem;

    // Parameterized constructor
    public void constructor(String n, String m, boolean s, boolean c) {
        this.missionName = n;
        this.craftModel = m;
        this.sensorArray = s;
        this.commSystem = c;
    }

    // Copy constructor
    public void copyConstructor(SpaceMission paste) {
        this.missionName = paste.missionName;
        this.craftModel = paste.craftModel;
        this.sensorArray = paste.sensorArray;
        this.commSystem = paste.commSystem;
    }

    // Getters for mission name, spacecraft model, sensor array, and communication system
    public String getMissionName() {
        return this.missionName;
    }
    public String getCraftModel() {
        return this.craftModel;
    }
    public boolean getSensorArray() {
        return this.sensorArray;
    }
    public boolean getCommSystem() {
        return this.commSystem;
    }
}