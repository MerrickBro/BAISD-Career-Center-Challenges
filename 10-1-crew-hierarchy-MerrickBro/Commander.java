// Create a Commander class that is a sub class of Astronaut.
public class Commander extends Astronaut {
   /*
    * Create a constructor that accepts a string and
    * assigns it to the attribute for Name in Astronaut.
    */
   public Commander(String n) {
      super(n);
   }
   /*
    * Create a String returning method named makeCriticalDecision
    * that returns: "[name] is making a critical decision."
    */
   public String makeCriticalDecision() {
      return (this.name + " is making a critical decision.");
   }
   /*
    * Create a String returning method named overseeCrewActivities
    * that returns: "[name] is overseeing crew activities."
    */
   public String overseeCrewActivities() {
      return (this.name + " is overseeing crew activities.");
   }
}