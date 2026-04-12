/**
 * The Commander class stores data about a commander,
 * which is a specialized type of astronaut, for the
 * Employee and Astronaut Classes programming challenge.
 */
public class Commander extends Astronaut {
   // Create a String attribute for commandSpecialty
   String commandSpecialty;

   /*
    * The no-arg constructor initializes the object with
    * empty strings for name, ID, missionName, missionRole,
    * and commandSpecialty, and 0.0 for salary.
    */
   public Commander() {
      this.name = "";
      this.id = "";
      this.salary = 0;
      this.missionName = "";
      this.missionRole = "";
      this.commandSpecialty = "";
   }
   /*
    * This constructor initializes the object with a name, ID,
    * salary, mission name, mission role, and command specialty.
    * 
    * @param n The name.
    * 
    * @param i The ID.
    * 
    * @param s The salary.
    * 
    * @param m The mission name.
    * 
    * @param r The mission role.
    * 
    * @param c The command specialty.
    */

   public Commander(String n, String i, double s, String m, String r, String c) {
      super(n, i, s, m, r);
      this.commandSpecialty = c;
   }

   /*
    * The setCommandSpecialty method sets the commandSpecialty field.
    * 
    * @param c The command specialty to use.
    */
   public void setCommandSpecialty(String c) {
     this.commandSpecialty = c;
   }
   /*
    * The getCommandSpecialty method returns the commandSpecialty field.
    * 
    * @return The command specialty.
    */
   public String getCommandSpecialty() {
      return this.commandSpecialty;
   }
}