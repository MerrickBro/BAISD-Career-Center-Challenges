// Create a Pilot class that is a subclass of Astronaut
public class Pilot extends Astronaut {
   /*
    * Create a constructor that accepts a string and
    * assigns it to the attribute for Name in Astronaut.
    */
   public Pilot(String n) {
      super(n);
   }
   /*
    * Create a String returning method named navigateSpacecraft
    * that returns: "[name] is navigating the spacecraft."
    */
   public String navigateSpacecraft() {
      return (this.name + " is navigating the spacecraft.");
   }

   /*
    * Create a String returning method names assistCommander
    * that returns: "[name] is assisting the Commander."
    */
   public String assistCommander() {
      return (this.name + " is assisting the Commander.");
   }
}