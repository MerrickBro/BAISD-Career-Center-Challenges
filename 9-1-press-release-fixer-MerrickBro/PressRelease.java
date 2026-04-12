import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class PressRelease{
    /**
     The sentenceCap method makes a copy of a string
     where in the copy the first letter of each sentence
     is capitalized.
     */
    
    // This is the first challenge where you will receive no additional guidance.  
    // --== Yeah, this is difficult now, I'm not searching as much though. ==--
    // Searched with GPT -= https://chatgpt.com/share/68ef8f56-25fc-800c-a6d8-361ba2a51860 =-
    
    public static String sentenceCap(String inp) {
        char[] chars = inp.toCharArray();
        boolean capPrimed = false;

        // Capitalize the first letter
        if (chars[0] != ' ' && chars[0] != '.' && chars[0] != '!' && chars[0] != '?') {
            chars[0] = Character.toUpperCase(chars[0]);
        }

        // Loop through each letter
        for (int i = 0; i < inp.length(); i++) {
            if (chars[i] == '.' || chars[i] == '!' || chars[i] == '?') { // Check if it's a sentence ender
                capPrimed = true; // If so, ready the capitalization
            }

            // Check the characters while capPrimed is 'true' so it doesn't try to capitalize something other than a letter
            if (capPrimed && chars[i] != ' ' && chars[i] != '.' && chars[i] != '!' && chars[i] != '?') {
                // If it's a letter and capPrimed is 'true', then we uppercase the letter
                chars[i] = Character.toUpperCase(chars[i]);
                // Turn off the capitalizer, y'know, to avoid all caps
                capPrimed = false;
            }
        }

        // Return the new string
        return new String(chars);
    }
    // -= I GOT IT THOUGH =-
    
    public static void main(String[] args) {
        String input;
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Enter a string.");
        input = keyboard.nextLine();
        System.out.println(sentenceCap(input));
        
        keyboard.close();
        System.exit(0);
    }
}
