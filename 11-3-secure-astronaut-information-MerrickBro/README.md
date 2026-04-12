# Challenge 11.3 - Secure Astronaut Information

The hackers from Agrabah are back and they've been accessing employee information that we've got stored in text files. We want to change things up and store our employee information in a binary file. It's not perfect, but it is at least a step in the right direction.

## Step 1

Complete the `Astronaut` class.
This class should have the following attributes:

- A String for `name`
- An int for `age`
- A String for `specialty`

The class should also have the following methods:

- A constructor that accepts `name`, `age`, and `specialty` that assigns values to their corresponding attributes.
- A static method `createAstronaut` that asks the user for `name`, `age`, and `specialty`, assigns them to their corresponding attributes, and returns an `Astronaut` object.
- A method `saveToFile` that accepts a `filename` to save to and saves the astronaut's information to a binary file with a .dat file extension.
- A method `loadFromFile` that accepts a `filename` to load and loads the astronaut's information from a binary file with a .dat file extension and then returns it.
- A method `getAstronautInfo` that returns information about the `Astronaut`.

## Step 2

Complete the `UserInterface` class.
This class should start with a menu loop with options for creating astronaut files, retrieving astronaut files, and closing the program.

- When creating an `Astronaut` file, the user should be asked for a `filename` and then create an `Astronaut` which will ask for information, and then save a file.
- When retrieving an `Astronaut` file, the user should be asked for a `filename` and then retrieve an `Astronaut` from a file and display the relevant information to the user.
- When selecting close, the program should gracefully close.
-

**NOTE:** If the user selects an invalid menu option, they should be notified and asked to select a different menu.

{Submit|assessment}(test-3455788452)
