/* The PasswordVerifier class stores data about a password
for the Password Verifier programming challenge. */
   public class PasswordVerifier {

    /*The isValid method determines whether a password is
      valid or not by calling other methods and checking the length.
      Returns true or false.*/
      public static boolean isValid(String input) {
         if (input.length() >= 8) {
            return hasUpperCase(input) && hasLowerCase(input) && hasDigit(input) && hasNoSpace(input);
         } else {
            return false;
         }
      }

    /*The hasUpperCase method determines whether a string
      has at least one uppercase character. Returns true or false.*/
      public static boolean hasUpperCase(String inp) {
         for (int i = 0; i < inp.length(); i++) {
            if (Character.isUpperCase(inp.charAt(i))) {
               return true;
            }
         }
         return false;
      }

    /*The hasLowerCase method determines whether a string
      has at least one lowercase character. Returns true or false.*/
      public static boolean hasLowerCase(String inp) {
         for (int i = 0; i < inp.length(); i++) {
            if (Character.isLowerCase(inp.charAt(i))) {
               return true;
            }
         }
         return false;
      }

    /*The hasDigit method determines whether a string
      has at least one numeric digit. Returns true or false*/
      public static boolean hasDigit(String inp) {
         for (int i = 0; i < inp.length(); i++) {
            if (Character.isDigit(inp.charAt(i))) {
               return true;
            }
         }
         return false;
      }

    /*The hasNoSpace method determines whether a string
      has at least one space (we know passwords cant have spaces). Returns true or false*/
      public static boolean hasNoSpace(String inp) {
         for (int i = 0; i < inp.length(); i++) {
            if (Character.isWhitespace(inp.charAt(i))) {
               return false;
            }
         }
         return true;
      }
   }