# 9-2 Password Verifier

Lately we've been having some issues with spies from Agrabah getting into our systems. We want to create a piece of software that ensures that everyone's password is secure enough. We need you to complete the `PasswordVerifier` class to make sure that all new passwords meet the following criteria:

- Minimum of 8 characters.
- Must contain one uppercase and one lowercase letter.
- Must contain at least one digit.

All of these conditions should be checked using the following methods:

- `isValid` - Calls `hasUpperCase`, `hasLowerCase`, and `hasDigit` as well as checks the password length. Returns true or false.
- `hasUpperCase` - Checks to see if the password has an uppercase letter. Returns true or false.
- `hasLowerCase` - Checks to see if the password has a lowercase letter. Returns true or false.
- `hasDigit` - Checks to see if the password has a digit. Returns true or false.

The isValid method will be called from `PasswordManager` and if all of the conditions are met, should receive a true response. All of the code in `PasswordManager` has been provided and is correct.
