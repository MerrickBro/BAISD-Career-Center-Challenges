public class Astronaut extends Employee {

    /*
   * The Astronaut class stores data about an astronaut,
   * which is a specific type of employee, for the
   * Employee and Astronaut Classes programming challenge.
     */

    // Create String attributes for missionName and missionRole
    String missionName;
    String missionRole;

    /*
  * The no-arg constructor initializes the object with
  * empty strings for name, ID, missionName, and missionRole,
  * and 0.0 for salary.
     */
    public Astronaut() {
        this.name = "";
        this.id = "";
        this.salary = 0;
        this.missionName = "";
        this.missionRole = "";
    }

    /*
 * This constructor initializes the object with
 * a name, ID, salary, mission name, and mission role.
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
     */
    public Astronaut(String n, String i, double s, String m, String r) {
        this.name = n;
        this.id = i;
        this.salary = s;
        this.missionName = m;
        this.missionRole = r;
    }

    /*
* The setMissionName method sets the missionName field.
* 
* @param m The mission name to use.
     */
    public void setMissionName(String m) {
        this.missionName = m;
    }

    /*
* The setMissionRole method sets the missionRole field.
* 
* @param r The mission role to use.
     */
    public void setMissionRole(String r) {
        this.missionRole = r;
    }

    /*
* The getMissionName method returns the missionName field.
* 
* @return The mission name.
     */
    public String getMissionName() {
        return this.missionName;
    }

    /*
* The getMissionRole method returns the missionRole field.
* 
* @return The mission role.
     */
    public String getMissionRole() {
        return this.missionRole;
    }
}
