@SuppressWarnings("FieldMayBeFinal")
// Make a class called Spacecraft
public class Spacecraft {
    // Attributes: name, fuelCapacity, currentFuel
    private String name;
    private double fuelCapacity;
    private double currentFuel;

    // Constructor: Accpets name and fuel capacity parameters
    public Spacecraft(String n, double fC, double cF) {
    // Assigns values for name, fuelCapaicity, and currentFuel
    this.name = n;
    this.fuelCapacity = fC;
    this.currentFuel = cF;
    }
    public void setAttributes(String n, double fC, double cF) {
        this.name = n;
        this.fuelCapacity = fC;
        this.currentFuel = cF;  
    }
    // String returning method named refuel that accepts a fuel ammount.
    public String refuel(double f) {
        if (f > this.fuelCapacity) { // If fuel amount is invalid return:
            // "Cannot refuel beyond the spacecraft's fuel capacity."
            return "Cannot refuel beyond the spacecraft's fuel capacity.";
        } else { // If fuel amount is valid add fuel amount to current fuel amount and return:
            this.currentFuel += f;
            // [name] has been refueled. Current fuel level: [currentFuel] liters.";
            return this.name + " has been refueled. Current fuel level: " + this.currentFuel + " liters.";
        }       
    }

    // String returning method named launch that has no parameters.
    public String launch() {
        if (this.currentFuel > 100) { // If currentFuel is over 100 liters
            // Subtract 95% of currentFuel from currentFuel
            this.currentFuel -= this.currentFuel*0.95;
            // Return: [name] has been launched! Current fuel level: [currentFuel] liters."
            return this.name + " has been launched! Current fuel level: " + this.currentFuel + " liters.";
        } else { // If currentFuel is below 100 liters
            // Return: "Insufficient fuel to launch [name]."
            return "Insufficient fuel to launch " + this.name;
        }
    }

    // Double returning method named getFuelLevel that has no paramters.
    public double getFuelLevel() {
        return this.currentFuel;
    }
    // String returning method named getName that has no parameters.
    public String getName() {
        return this.name;
    }
    // Double returning method named getFuelCapacity that has no parameters.
    public double getFuelCapacity() {
        return this.fuelCapacity;
    }
    // The three methods above just return one thing each.
}