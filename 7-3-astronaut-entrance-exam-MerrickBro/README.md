# 7-3 Astronaut Entrance Exam

Great news! Our space programs have been extremely successful the past few months. We need to do some more hiring, but the applicant pool is much larger this time around. We'll still use your old code with the second round of testing, but we've decided to create a 20 question multiple choice test to weed out the weakest candidates quickly. Applicants will receive a printed test booklet and be asked to enter their answers using your application. Don't worry, here are the answers (note the order is vertical first):

```md
1. B    6. A    11. B   16. C
2. D    7. B    12. C   17. C
3. A    8. A    13. D   18. B
4. A    9. C    14. A   19. D
5. C   10. D    15. D   20. A
```

## Step 1

Complete the `ExamGrader` class. This class should have two character arrays (to hold the correct answers, and do hold the applicant's answers). It should also have an integer array (to hold the question numbers for which ones the applicant got wrong). It should also have two integer integer instance variables to hold the number of questions the applicant got correct and the number they got wrong. Finally, it should have the following methods:
>
> - `ExamGrader` - A constructor that accepts the applicant's answers as a character array and calls the `gradeExam` method.
> - `GradeExam` - A method that compares the applicant's answers against the correct answers to determine the number of correct and incorrect answers, then calls the `makeMissedArray` method.
> - `makeMissedArray` - A method that uses the number of incorrect answers to create an integer array of that size and then compares the applicant`s answers with the correct answers again to the array with the question numbers with incorrect answers.
> - `passed` - A method that checks to see if the number of correct answers is larger than 15 and returns true if the applicant passed or false if they failed.
> - `totalIncorrect` - A method that just returns the number of questions that the user got wrong from the appropriate instance variable.
> - `totalCorrect` - A method that just returns the number of questions that the user got right from the appropriate instance variable.
> - `questionsMissed` - A method that creates a new array that copies the array made in `makeMissedArray` and then returns the new temporary array. It may be tempting to just return the array made in `makeMissedArray` but be warned, if the user gets 0 questions wrong, we need this to return null, not 0. Making a copy is the easiest way to achieve this.

## Step 2

Complete the `ExamPanel` class. This class should be the class that applicants will interact with. It should start by creating a string for input, a constant final for the number of questions, a character array for the answers to be stored in, and an integer array to store the questions that the applicant got wrong.

Next, it should display: "Enter your answers to the exam questions. (Make sure Caps Lock is ON!)"
It should then enter a loop that will step through each question. At each question, the user should be asked, "Question [question number here]: " and the user should then be able to enter a value.
You should have input validation of some sort on this and display, "ERROR: Valid answers are A, B, C, or D." and then ask for an answer again if the user enters an invalid answer.

Once the applicant has entered all of their answers, they should be handed off to an `ExamGrader` object to be graded as appropriate and the application should begin its outputs as follows:

> "Correct answers: `total correct`"
> "Incorrect answers: `total incorrect`"
> "You passed the exam." [=== OR ===] "You failed the exam."
> "You missed the following questions: `number for each missed question separated by a space`"
