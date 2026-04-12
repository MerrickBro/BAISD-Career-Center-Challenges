import java.util.ArrayList;

/**
 * The ExamGrader class stores data about an applicant's exam
 * for the Astronaut Entrance Exam programming challenge.
 */

// Create a public class named ExamGrader
public class ExamGrader {
    // Instance variables:
    char[] correctAnswers = {'B','D','A','A','C','A','B','A','C','D','B','C','D','A','D','C','C','B','D','A'}; // to hold all correct answers.
    char[] applicantAnswers; // to hold the applicant's answers.
    ArrayList<Integer> missedQuestions = new ArrayList<>(); // to hold the numbers of questions that the applicant missed.
    int totalCorrect; // to hold the number of correct answers.
    int totalIncorrect; // to hold the number of incorrect answers.

    /* The constructor copies an array of answers to the applicantAnswers field
     and calls the gradeExam method.
     @param applicant The array of answers to copy to the instance array. */
    public ExamGrader(char[] answers) {
        applicantAnswers = answers;
    }

    /* The gradeExam method compares the applicant's answers to the correct answers,
     determines the number of correct and incorrect answers,*/
    public void gradeExam() {
        
    }

    /*
     The passed method checks if the number of correct answers is greater than 15.
     @return true if the applicant passed, false otherwise.
     */
    public boolean passed() {
        if (totalCorrect() > 15) {
            return true;
        } else {
            return false;
        }    
    }

    /*
     The totalCorrect method returns the number of correct answers.
     @return The number of correct answers.
     */
    public int totalCorrect() {
        totalCorrect = 0;
        for(int j = 0; j < 20; j++) {
            if (applicantAnswers[j]==correctAnswers[j]) {
                totalCorrect++;
            }
        }
        return totalCorrect;
    }

    /*
     The totalIncorrect method returns the number of incorrect answers.
     @return The number of incorrect answers.
     */
    public int totalIncorrect() {
        for(int j = 0; j < 20; j++) {
            if (applicantAnswers[j] != (correctAnswers[j]) && applicantAnswers[j] != '-') {
                totalIncorrect++;
            }
        }
        return totalIncorrect;
    }

    /*
     The questionsMissed method returns an array containing 
     the numbers of the questions that were missed.
     @return An array of missed question numbers, or null if no questions were missed.
     */
    public ArrayList<Integer> questionsMissed() {
        for(int j = 0; j < 20; j++) {
            if (applicantAnswers[j] == '-') {
                missedQuestions.add(j+1);
            }
        }
        return missedQuestions;
    }
}