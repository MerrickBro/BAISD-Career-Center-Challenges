import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")
public class SpaceNumberCruncher {
/* The static double array returning method convertToDoubleArray accepts an input.
   It should split the input at commas and verify that the input for each value is valid.
   If the input is good, it should be included in a double array, otherwise, the value
   should be 0.0 and still be included. The double array should be returned.
*/
static double[] convertToDoubleArray(String data) {
   String currentNum = "";
   double currentDouble = 0;
   int totalNum = 1;
   int selectedNum = 0;
   for (int i = 0; i < data.length(); i++) {
      if (data.charAt(i) == ',') {
         totalNum++;
      }
   }
   double[] convertedArray = new double[totalNum];
   // System.out.println(data);
      for (int j = 0; j < data.length(); j++) {
         switch (data.charAt(j)) {
            case ' ' -> {}
            case ',' -> {
               currentDouble = parseValue(currentNum);
               convertedArray[selectedNum] = currentDouble;
               // System.out.println(Arrays.toString(convertedArray));
               // System.out.println(currentNum);
               // System.out.println(currentDouble);
               // System.out.println(convertedArray[selectedNum]);
               currentNum = "";
               selectedNum++;
            }
            default -> currentNum = currentNum + data.charAt(j);
         }
   }
   convertedArray[selectedNum] = parseValue(currentNum);
   // System.out.println(Arrays.toString(convertedArray));
   return convertedArray;
}

// Invalid values count as 0.0.
static double parseValue(String num) {
   try {
      return Double.parseDouble(num);
   } catch (NumberFormatException e) {
      return 0.0;
   }
}

/* The static double returning array calculateAverage should accept a double 
   array as a parameter. It should return the average for all of the values 
   (total/number of elements) or 0.0 if the array has 0 elements.
*/
static double calculateAverage(double[] arr) {
   double totalNum = 0;
   for (int i = 0; i < arr.length; i++) {
      totalNum += arr[i];
   }
   return totalNum/arr.length;
}

/* The static double returning method findHighest acccepts a double array as 
   a parameter. It should determine the highest number in the array and return it.
*/
static double findHighest(double[] arr) {
   double highest = 0;
   for (int i = 0; i < arr.length; i++) {
      if (arr[i] > highest) {
         highest = arr[i];
      }
   }
   return highest;
}

/* The static double returning method findLowest accepts a double array as a parameter.
   It should determind the lowest number in the array and return it.
*/
static double findLowest(double[] arr) {
   double lowest = arr[0];
   for (int i = 0; i < arr.length; i++) {
      if (arr[i] < lowest) {
         lowest = arr[i];
      }
   }
   return lowest;
}

// Main method
   public static void main(String[] args) {
      // Variables
      String dataString;
      double highest;
      double lowest;
      double average;
      // Scanner
      Scanner input = new Scanner(System.in);
      // Ask: "Enter space probe data (comma-separated numeric values): "
      System.out.println("Enter space probe data (comma-separated numeric values): ");
      do {
         // Get input
         dataString = input.nextLine();
       
         // Convert to double array
         
         // Verify the length of the array is longer than 0.
         if (convertToDoubleArray(dataString).length <= 0) {
            // If it isn't, display: "Invalid input. Please provide numeric values."
            System.out.println("Invalid input. Please provide numeric values.\nExample: '1247.23, 1293.51, 93442.27'");
         }
         
      } while (convertToDoubleArray(dataString).length <= 0);
      
      double[] doubleArray = convertToDoubleArray(dataString);

      // Determine the average.
      average = calculateAverage(doubleArray);
      // Determine the highest.
      highest = findHighest(doubleArray);
      // Determine the lowest.
      lowest = findLowest(doubleArray);

      // Display: 
      // "Space Probe Data Statistics:"
      System.out.println("\nSpace Probe Data Statistics: ");
      // "Average measurement: [average]"
      System.out.println("Average measurement: " + average);
      // "Highest measurement: [highest]"
      System.out.println("Highest measurement: " + highest);
      // "Lowest measurement: [lowest]"
      System.out.println("Lowest measurement: " + lowest);
      
      System.exit(0);
      input.close();
   }
}