import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class GForceTest {
    public static double getScore(double score, Scanner input) {
      System.out.println("Enter the " + getNumber((int) score) + "score:");
      return input.nextDouble();
    }
    public static String getNumber(int score) {
        return switch (score) {
            case 1 -> "first";
            case 2 -> "second";
            case 3 -> "third";
            case 4 -> "fourth";
            default -> "fifth";
        };
    }
    public static String determineGrade(double score) {
      if (score > 9.0) {
        return "It's over 9.000 !!";
      } else if (score > 6.0 && score <= 9.0) {
        return "Excel";
      } else if (score > 3.0 && score <= 6.0) {
        return "Pass";
      } else {
        return "Fail";
      }
    }
    public static double calcAverage(double s1, double s2, double s3, double s4, double s5) {
      return (s1 + s2 + s3 + s4 + s5) / 5;
    }
    
/*
| Score    | Grade    |
|--------- |----------|
| Over 9.1 | Warning  |
| 6.1-9.0  | Excel    |
| 3.1-6.0  | Pass     |
| 1.0-3.0  | Fail     |
*/
    public static void main(String[] args) {
      // Variables for scores and average.
      double score1 = 1;
      double score2 = 2;
      double score3 = 3;
      double score4 = 4;
      double score5 = 5;
      double average;
      // Keyboard scanner
      Scanner input = new Scanner(System.in);

      // Get each of the scores
      score1 = getScore(score1, input);
      score2 = getScore(score2, input);
      score3 = getScore(score3, input);
      score4 = getScore(score4, input);
      score5 = getScore(score5, input);

      // Get the average using the calcAverage method you created above
      average = calcAverage(score1, score2, score3, score4, score5);

      // Display the letter grades, the average, and an overall grade.
      System.out.println("Here are the grades and the average:");
      System.out.println("Score 1: " + determineGrade(score1));
      System.out.println("Score 2: " + determineGrade(score2));
      System.out.println("Score 3: " + determineGrade(score3));
      System.out.println("Score 4: " + determineGrade(score4));
      System.out.println("Score 5: " + determineGrade(score5));
      System.out.printf("Average score: %.2f\n", average);
      System.out.printf("Average Grade: %s\n", determineGrade(average));

      // What's the last thing you should always do in your main method?
      input.close();
      System.exit(0);
    }
}