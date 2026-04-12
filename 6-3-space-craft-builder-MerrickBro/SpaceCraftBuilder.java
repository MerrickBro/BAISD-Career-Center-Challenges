@SuppressWarnings("unused")
public class SpaceCraftBuilder {
    // Instance variables:
    String craftName;
    int crewCapacity;
    double fuelCapacity;
    int currentCrew = 0;
    double currentFuel = 0;

    // Constructor that accepts name, cCapacity, and fCapacity
    public SpaceCraftBuilder(String cName, int cCapacity, double fCapacity) {
        // Set craftName, crewCapacity, and fuelCapacity to the values of their local variable counterparts.
        this.craftName = cName;
        this.crewCapacity = cCapacity;
        this.fuelCapacity = fCapacity;
        // Set currentCrew and currentFuel to 0
        this.currentCrew = 0;
        this.currentFuel = 0;
    }

    // Create a method to board crew members onto the spacecraft named boardCrew that takes a number of crew members.
    public boolean boardingCheck(int cCount) {
        // Check if there is enough capacity to board the crew members.
        if ((this.currentCrew + cCount) <= crewCapacity) { // Add the members and return true if there is enough space,
        this.currentCrew =+ cCount;
        return true;
        } else { // or do nothing and return false if there isn't.
        return false;
        }
    }

    // Create a method to refuel the spacecraft named refuel that takes an amount of fuel.
    public void refuelProccess(double amount) {
        // Set the value of currentFuel using this formula:
        currentFuel = Math.min(currentFuel + amount, fuelCapacity);
    }

    // Create a method to launch the spacecraft named launch that takes a destination.
    public void launchingProccess(String dest) {
        // Check if there are crew members on board and enough fuel for the journey
        if (this.currentCrew > 0 && this.currentFuel >= (this.fuelCapacity/2)) {
            // If there are, display, "Spacecraft '[craftName]' successfully launched to [destination]!"
            System.out.println("Spacecraft " + this.craftName + " successfully launched to " + dest + "!");
            // Deduct half of the fuel from currentFuel.
            this.currentFuel = this.currentFuel - (this.fuelCapacity/2);
        } else { // If there weren't enough crew or fuel (else)    
            // Display: "Launch failed. Insufficient crew or fuel."
            System.out.println("Launch failed. Insufficient crew or fuel.");
        }
    }

    // Create getters for current crew and current fuel
    // getCurrentCrew
    public int getCurrentCrew() {
        return this.currentCrew;
    }
    // getCurrentFuel
    public double getCurrentFuel() {
        return this.currentFuel;
    }
}