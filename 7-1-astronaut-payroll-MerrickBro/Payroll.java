// Create a public class named Payroll and design the class based on
// the comments found below. Block comments indicate a new method.
public class Payroll {

  // Create a constant integer named NUM_ASTRONAUTS and set it to 7.
  int NUM_ASTRONAUTS = 7;

  // Create an integer array called astronautId and give it the values:
    // 5658845, 4520125, 7895122, 8777541, 8451277, 1302850, 7580489
    int[] astronautId = {5658845, 4520125, 7895122, 8777541, 8451277, 1302850, 7580489};

    // Array to hold hours worked as integers the size of NUM_ASTRONAUTS
    int[] hours = new int[NUM_ASTRONAUTS];

    // Array to hold pay rates as doubles the size of NUM_ASTRONAUTS
    double[] payRate = new double[NUM_ASTRONAUTS];

    // Array to hold gross wages as doubles the size of NUM_ASTRONAUTS
    double[] wages = new double[NUM_ASTRONAUTS];

    /*
    The getGrossPay method returns the gross pay for the astronaut
    whose data is stored at a specified element of each array.
    @param i The specified element.
    @return The value stored at the specified element.
    */
    double getGrossPay(int i) {
        return wages[i];
    }

    /*
    The setAstronautIdAt method stores an ID number at a specified 
    element of the astronautId array.
    @param i The specified element.
    @param id The ID number to store.
    */
//    void setAstronautIdAt(int i, int id) {
//      astronautId[i] = id;
//    }

    /*
    The setHoursAt method stores a number of hours at a specified 
    element of the hours array.
    @param i The specified element.
    @param h The number of hours to store.
    */
    void setHoursAt(int i, int h) {
      hours[i] = h;
    }

    /*
    The setPayRateAt method stores a pay rate at a specified 
    element of the payRate array.
    @param i The specified element.
    @param p The pay rate to store.
    */
    void setPayRateAt(int i, double p) {
      payRate[i] = p;
    }
    
    /*
    The getAstronautIDAt method returns the ID number at a 
    specified element of the astronautId array.
    @param i The specified element.
    @return The ID number found at element i.
    */
    String getAstronautIDAt(int i) {
      return "" + astronautId[i];
    }

    /*
    The getHoursAt method returns the hours found at a specified 
    element of the hours array.
    @param i The specified element.
    @return The hours found at element i.
    */
    int getHoursAt(int i) {
      return hours[i];
    }

    /*
    The getPayRateAt method returns the pay rate found at a 
    specified element of the payRate array.
    @param i The specified element.
    @return The pay rate found at element i.
    */
    double getPayRateAt(int i) {
      return payRate[i];
    }

    /*
    The setGrossPay method produces the wage at a 
    specified element of the wages array.
    @param i The specified element.
    @return The pay rate found at element i.
    */
    void setGrossPay(int i, double p, int h) {
      wages[i] = h * p;
    }

}