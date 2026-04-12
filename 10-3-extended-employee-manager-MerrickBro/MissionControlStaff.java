/**
 * The MissionControlStaff class stores data about staff
 * working in mission control, for the Employee and Astronaut
 * Classes programming challenge.
 */
public class MissionControlStaff extends Employee {
// Create a String attribute for role
String role;
/*
 * The no-arg constructor initializes the object with
 * empty strings for name, ID, and role, and 0.0 for salary.
 */
public MissionControlStaff() {
  this.name = "";
  this.id = "";
  this.salary = 0;
  this.role = "";
}
/*
 * This constructor initializes the object with
 * a name, ID, salary, and role.
 * 
 * @param n The name.
 * 
 * @param i The ID.
 * 
 * @param s The salary.
 * 
 * @param r The staff role.
 */
public MissionControlStaff(String n, String i, double s, String r) {
  this.name = n;
  this.id = i;
  this.salary = s;
  this.role = r;
}
/*
 * The setRole method sets the role field.
 * 
 * @param r The staff role to use.
 */
public void setRole(String r) {
  this.role = r;
}

/*
 * The getRole method returns the role field.
 * 
 * @return The staff role.
 */
public String getRole() {
  return this.role;
}
}