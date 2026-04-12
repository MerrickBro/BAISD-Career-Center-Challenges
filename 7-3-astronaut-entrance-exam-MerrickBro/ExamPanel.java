import java.util.ArrayList;
import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class ExamPanel {
    public static void main(String[] args) {
        // Declare variables for storing user answers, constants for the number of questions, and a scanner for input.
        char[] applicantAnswers = new char[20]; // 0-19
        ArrayList<Integer> missedQuestions = new ArrayList<>();

        Scanner input = new Scanner(System.in);
        
        // Prompt the user to enter answers for the exam questions.
        System.out.println("You will be asked 20 questions. You may only enter 'A', 'B', 'C', and 'D', entering anything else will result in a missed question.");

        // Loop through each question and collect the user's answer.
        char userAnswer;
        for(int j = 0; j < 20; j++) {
            System.out.println("What's the answer for question #" + (j + 1) + " ?");
            userAnswer = input.nextLine().toUpperCase().charAt(0);  
            if(userAnswer == 'A' || userAnswer == 'B' || userAnswer == 'C' || userAnswer == 'D') { // Ensure input validation (accept only A, B, C, or D).
                applicantAnswers[j] = userAnswer;
            } else {
                System.out.println("Please input a proper answer next time.\n.");
                missedQuestions.add(j);
            }
        }

        // Then go through missed answers once.
        for(int j = 0; j < missedQuestions.size(); j++) {
            System.out.println("What's the answer for question #" + (missedQuestions.get(j)+1) + " ?");
            userAnswer = input.nextLine().toUpperCase().charAt(0);  
            if(userAnswer == 'A' || userAnswer == 'B' || userAnswer == 'C' || userAnswer == 'D') { // Ensure input validation (accept only A, B, C, or D).
                applicantAnswers[missedQuestions.get(j)] = userAnswer;
            } else {
                System.out.println("Improper answer.\n.");
                applicantAnswers[missedQuestions.get(j)] = '-';
            }
        }
        
        // Create an ExamGrader object using the collected answers.
        ExamGrader grader = new ExamGrader(applicantAnswers);
        grader.applicantAnswers = applicantAnswers;
    
        // Display the number of correct and incorrect answers, whether the applicant passed or failed,
        System.out.println("You got " + grader.totalCorrect() + " answers correct.");
        System.out.println("You got " + grader.totalIncorrect() + " answers incorrect.\n.\n.");
        if (grader.passed()) {
            System.out.println("You have passed!\n.");
        } else {
            System.out.println("You have not passed.\n.");
        }
        // and which questions were missed (if any).
        System.out.println("You missed " + missedQuestions.size() + " questions.");
        System.out.println(grader.questionsMissed());
        //System.out.println("\n\n Your answers.");
        //System.out.println(applicantAnswers);

        // Close the scanner.
        input.close();
    }
    // A method for input validation.
    // This method accepts a character parameter and ensures that the answer is one of: A, B, C, or D.
    // If the answer is invalid, prompt the user again for a valid answer.
}
