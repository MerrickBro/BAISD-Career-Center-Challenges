// Create an astronaut class.
public class Astronaut {
   /*
    * Create instance variables for the astronaut's first name,
    * last name, and an array of strings for their skills.
    */
   String firstName;
   String lastName;
   String[] skills;

   /*
    * Create a constructor that accepts first name, last name, and
    * the array of skills as parameters and assigns their values to
    * the corresponding instance variables you made earlier.
    */
   public Astronaut(String fn, String ln, String[] sk) {
      this.firstName = fn;
      this.lastName = ln;
      this.skills = sk;
   }

   /*
    * Create a string returning method named getAstronautID. This method
    * should combine the first three letters of the last name with the
    * last three letters of the first name, followed by the number of
    * skills the astronaut has. These should be combined in order. The
    * whole thing should then be converted to upper case and returned.
    */
   public String getAstronautID() {
      return (this.firstName.substring(0, 3).toUpperCase() +
            this.lastName.substring(0, 3).toUpperCase() +
            this.skills.length);
   }

   /*
    * Create a string returning method named getFullName that returns
    * the combination of first and last name with a space between.
    */
   public String getFullName() {
      return this.firstName + " " + this.lastName;
   }

   /*
    * Create a string array returning method named getSkills that returns
    * an array of skills assigned to this user.
    */
   public String[] getSkillSet() {
      return this.skills;
   }
}