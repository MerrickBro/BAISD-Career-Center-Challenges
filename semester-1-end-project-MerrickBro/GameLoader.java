import java.util.Scanner;

public class GameLoader {
    // -== Variables ==-
    static Scanner input = new Scanner(System.in);
    static int setNumber = 999;
    static int playerGuess = 0;
    static int totalPlayerGuesses = 0;
    static int currentPlayerGuesses = 0;
    static int playerGuessRoundLimit = 99999; // Crazy number so the first round basically doesn't have a limit.
    static int playerWins = 0;
    static int winsRecord = 0;
    static int playerChoice;
    static int playerGameChoice;
    
    // -== Methods ==-
        static void numberGuessingGame() {
            do { 
                setNumber = (int)(Math.random() * 100) + 1;
                playerGuess = 999;
                currentPlayerGuesses = 0;
                
                if (playerWins < 1) {
                    System.out.println("\nReady to build your win streak?");
                } else {
                    System.out.println("\nDo you want to continue?");
                }
                System.out.println("1.) Yes");
                System.out.println("2.) Quit");
                System.out.print("\nEnter your choice: ");
                playerGameChoice = input.nextInt();

                while ((playerGameChoice == 1) && (setNumber != playerGuess) && (currentPlayerGuesses < playerGuessRoundLimit)) {
                    if (currentPlayerGuesses == 0) {
                        System.out.print("\nEnter your guess: ");
                        playerGuess = input.nextInt();
                        currentPlayerGuesses++;
                        totalPlayerGuesses++;
                    } else {
                        if (playerGuess > setNumber) {
                            System.out.println("\nSet number is LOWER,");
                        } else {
                            System.out.println("\nSet number is HIGHER,");
                        }
                        System.out.print("Try again: ");
                        playerGuess = input.nextInt();
                        currentPlayerGuesses++;
                        totalPlayerGuesses++;
                    }
                }

                if (playerGameChoice != 2) {
                    if (setNumber == playerGuess) {
                        playerWins++;
                        if (playerWins > winsRecord) {
                            winsRecord = playerWins;
                        }
                        playerGuessRoundLimit = currentPlayerGuesses;
                    } else {
                        System.out.println("\nLooks like you ran out of guesses this round..!");
                        playerWins = 0;
                        playerGuessRoundLimit = 99999;
                    }
    
                    System.out.println("\nThe set number was: " + setNumber + ".");
                    System.out.println("It took you " + currentPlayerGuesses + " tries this time.");
                    if (playerWins == 1) {
                        System.out.println("You now have " + playerWins + " win.");
                    } else {
                        System.out.println("You now have " + playerWins + " wins.");
                    }
                    System.out.println("You now have " + totalPlayerGuesses + " total guesses.");
                }
            } while (playerGameChoice != 2);

            if (winsRecord == 1) {
                System.out.println("\nYour highest win streak was " + winsRecord + " win!");
            } else {
                System.out.println("\nYour highest win streak was " + winsRecord + " wins!");
            }
        }
        
    // -== Program ==-
    public static void main(String[] args) {
        do {
            System.out.println("\n---=== Menu: ==--");
            System.out.println("1.) Play Game");
            System.out.println("2.) How To Play / Instructions");
            System.out.println("3.) Quit");
            System.out.print("\nEnter your choice: ");
            playerChoice = input.nextInt();
            
            // Based on the user's input, do the following:
            switch (playerChoice) {
                case 1 -> {numberGuessingGame();}

                case 2 -> {
                    System.out.println("\nInstructions: ");
                    System.out.println("The player is to guess the set number between 1-100 (Inclusive), and will be told if they are above or below said set number.");
                    System.out.println("Once the player guesses the number, they have the choice to continue in order to increase their win streak, or give up and keep the streak they have.");
                    System.out.println("When choosing to play again, you must guess the number in or under the same amount of tries than last time, or else you lose all of your wins. Good luck.");
                }

                case 3 -> {System.out.println("\nThank you for using this program :}\n");}
                default -> System.out.println("Invalid choice. Please try again.");}
                
            } while (playerChoice != 3);
                
            input.close();
            System.exit(0);
        }
    }