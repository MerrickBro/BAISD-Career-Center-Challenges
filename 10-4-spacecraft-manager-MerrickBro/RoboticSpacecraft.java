// Create a RoboticSpacecraft class that is a subclass of Spacecraft
public class RoboticSpacecraft extends Spacecraft {
    // Create a String attribute for instruments
    String instruments;
    // Create a String attribute for powerSource
    String powerSource;

    // Create a constructor for RoboticSpacecraft with the following parameters:
    public RoboticSpacecraft(String name, String launchDate, String instruments, String powerSource) {
        super(name, launchDate);
        // String instruments
        this.instruments = instruments;
        // String powerSource
        this.powerSource = powerSource;
    }

    // Create a String returning method named operateInstruments that accepts no arguments
        // Return: "Operating instruments: [instruments]
    public String operateInstruments() {
        return "Operating instruments: " + this.instruments;
    }  

    // Extra methods so those attributes are "used"
    public String getPowerSource() {
        return this.powerSource;
    }
}