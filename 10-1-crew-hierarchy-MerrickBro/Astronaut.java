// Create an astronaut class.
public class Astronaut {
   // Create a String attribute for name
   String name;
   /*
    * Create a constructor that accepts a string and
    * assigns it to the attribute for Name.
    */
   public Astronaut(String n) {
      this.name = n;
   }
   /*
    * Create a String returning method named getName
    * that returns the name attribute.
    */
   public String getName() {
      return this.name;
   }
   /*
    * Create a String returning method named performBasicTask
    * that returns: [name] is performing a basic task.
    */
   public String performBasicTask() {
      return (this.name + " is performing a basic task.");
   }
}