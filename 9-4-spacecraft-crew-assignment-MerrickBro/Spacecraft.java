// Create the Spacecraft Class
public class Spacecraft {
  /*
   * Create instance variables for name, capacity, current crew
   * count, and an array for astronauts assigned to this craft.
   */
  String name;
  int capacity;
  int currentCrewCount;
  Astronaut[] assignedAstronauts;

  /*
   * Create a constructor that accepts a string for name and an
   * int for capacity and then assigns those values to their
   * corresponding instance variables as well as assigning a
   * value to the size of the assigned astronauts array.
   */
  public Spacecraft(String n, int c) {
    this.name = n;
    this.capacity = c;
    this.currentCrewCount = 0;
    this.assignedAstronauts = new Astronaut[c];
  }

  /*
   * Create a String returning method named getName that
   * returns the name of the spacecraft.
   */
  public String getName() {
    return this.name;
  }

  /*
   * Create an integer returning method named getCapacity
   * that returns the capacity of the spacecraft
   */
  public int getCapacity() {
    return this.capacity;
  }

  /*
   * Create an Astronaut array returning method named
   * getAssignedAstronauts that returns an array of
   * astronaut objects assigned to the spacecraft.
   */
  public Astronaut[] getAssignedAstronauts() {
    return this.assignedAstronauts;
  }

  /*
   * Create a void returning method named assignAstronauts
   * that accepts an astronaut object as a parameter.
   */
  public void assignAstronauts(Astronaut a) {
    // If the number of current crew reaches capacity display:
    if (this.currentCrewCount >= this.capacity) {
      // "Spacecraft [name] is already at full capacity. Moving on."
      System.err.println(this.name + " is already at full capacity. Moving on.");
    } else {
      // Use a loop to step through the assigned astronauts array.
      for (int i = 0; i < assignedAstronauts.length; i++) {
        // When a null element is found, replace with current astronaut.
        if (this.assignedAstronauts[i] == null) {
          this.assignedAstronauts[i] = a;
          // Add one to the crew counter.
          this.currentCrewCount++;
          // Break the loop.
          break;
        }
      }
    }
  }
}