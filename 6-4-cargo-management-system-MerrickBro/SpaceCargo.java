// Create a public class named SpaceCargo
public class SpaceCargo {
    // Instance variables for cargoName, cargoWeight, and cargoDestination.
    String cargoName;
    double cargoWeight;
    String cargoDestination;
    
    // Create a constructor that has arguments for name, weight, and destination.
    public SpaceCargo(String cName, double cWeight, String cDestination) {
        // Assign the values of the arguments to the appropriate instance variables.
        this.cargoName = cName;
        this.cargoWeight = cWeight;
        this.cargoDestination = cDestination;
    }

    // Create a method to calculate shipping cost based on weight and destination.
    public double calculateShippingCost() {
        // Create a shipping cost per ton variable and set the value to 1000
        int PPT = 1000; // Price-Per-Ton
        // Return the shipping cost multiplied by the cargo weight.
        return this.cargoWeight * PPT;
    }

    // Create a method to display the details of the cargo as follows:
    public String details() {
        // "Cargo Name: " + [cargoName] + " -=- Weight: " + [cargoWeight] + " tons, Destination: " + [cargoDestination]
        return "Cargo Name: " + this.cargoName + " -=- Weight: " + this.cargoWeight + " tons, Destination: " + this.cargoDestination;
    }
}