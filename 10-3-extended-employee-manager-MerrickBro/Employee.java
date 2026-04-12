// Create a class for Employee
public class Employee {
   // Create String attributes for Employee for name, id, and a double for salary.
   String name;
   String id;
   double salary;
   /*
   * The no-arg constructor initializes the object with
   * empty strings for name and ID, and 0.0 for salary.
   */
  public Employee() {
   this.name = "";
   this.id = "";
   this.salary = 0;
  }
  
  /*
  * This constructor initializes the object with a name, ID, and salary.
  * 
  * @param n The name.
  * 
  * @param i The ID.
  * 
  * @param s The salary.
  */
 public Employee(String n, String i, double s) {
   this.name = n;
   this.id = i;
   this.salary = s;
 }
 
 /*
 * The setName method sets the name field.
 * 
 * @param n The name to use.
 */
public void setName(String n) {
   this.name = n;
}

/*
* The setID method sets the ID field.
* 
* @param i The ID to use.
*/
public void setID(String i) {
   this.id = i;
}

/*
* The setSalary method sets the salary field.
* 
* @param s The salary to use.
*/
public void setSalary(double s) {
   this.salary = s;
}

/*
* The getName method returns the name field.
* 
* @return The name.
*/
public String getName() {
   return this.name;
}

/*
* The getID method returns the ID field.
* 
* @return The ID.
*/
public String getID() {
   return this.id;
}

/*
* The getSalary method returns the salary field.
* 
* @return The salary.
*/
public double getSalary() {
   return this.salary;
}
}