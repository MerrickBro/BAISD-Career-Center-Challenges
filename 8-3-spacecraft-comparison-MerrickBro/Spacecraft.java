// Create a class for Spacecraft.
public class Spacecraft {
    // A string for the name and a double for payload.
    String name;
    double payload;
    
    // A constructor with name and payload as parameters that assigns the appropriate values.
    public Spacecraft(String n, double p) {
        this.name = n;
        this.payload = p;
    }
    
    // A String returning method named getSpacecraftName that returns the name.
    public String getSpacecraftName() {
        return this.name;
    }
    
    // A void returning method named setSpacecraftName with the name as a paremter that assigns a value to the name field.
    public void setSpacecraftName(String n) {
        this.name = n;
    }
    
    // A double returning method named getPayloadCapacity that returns the payload.
    public double getPayloadCapacity() {
        return this.payload;
    }
    
    // A void returning method named setPayloadCapacity with the payload as a parameter that assigns a value to the payload field.
    public void setPayloadCapacity(double p) {
        this.payload = p;
    }

    // A toString override that returns the following String:
    @Override
    public String toString() {
        // "Spacecraft: [name], Payload Capacity: [capacity] kg"
        return "Spacecraft: " + this.name + ", Payload Capacity: " + this.payload + " kg";
    }
    
    // A boolean returning method named equals with the other spacecraft object as a parameter that compares the attributes of the two spacecraft to determine if they are equal both in name and in capacity.
    boolean equals(Spacecraft other) {
        return this.payload == other.payload;
    }
    // A boolean returning method named greaterThan with the other spacecraft object as a parameter that compares the capacity to determine if the current spacecraft has a larger payload than the other spacecraft.
    boolean greaterThan(Spacecraft other) {
        return this.payload > other.payload;
    }
    // A boolean returning method named lessThan with the other spacrcraft object as a parameter that compares the capacity to determine if the current spacecraft has a smaller payload than the other spacecraft.
    boolean lessThan(Spacecraft other) {
        return this.payload < other.payload;
    }

}