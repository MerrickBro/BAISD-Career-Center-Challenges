# 9-4 Spacecraft Crew Assignment

We've got some astronauts trained and some spacecraft assembled, but now it's time to start putting astronauts into their crafts. We need your help to create some software that helps us to keep track of who is where, and what they're doing. For this solution, you will need three classes to be successful: `MissionControl`, `Astronaut`, and `Spacecraft`.

## Step 1

Complete the `Astronaut` class.  Each astronaut should have a `firstName`, a `lastName`, and an array up to five `skills`.
You will also need the following methods:

- A constructor to create an astronaut object and assign values for `firstName`, `lastName`, and the `skills`.
- A method named `getFullName` that returns the combined first and last name with a space between.
- A method named `getSkillSet` that returns the `skills` array.
- A method named `getAstronautID` that creates a unique and meaningful `astronautID` by combining the capitalized first three letters of the `lastName` with the capitalized last three letters of the `firstName` and adding the **number** of non-null `skills` present to the end.

## Step 2

Complete the `Spacecraft` class. Each spacecraft should have a `name`, a crew `capacity`, a `currentCrew` counter, and an array to hold `assignedAstronauts` up to the capacity of the craft.
You will also need the following methods:

- A constructor to create a spacecraft object and assign values for `name`, crew `capacity`, and `assignedAstronauts`.
- A method named `getName` that returns the name of the spacecraft.
- A method named `getCapacity` that returns the `capacity` of the spacecraft as an integer.
- A method named `getAssignedAstronauts` that returns an array of astronauts assigned to the craft.
- A method named `assignAstronaut` that adds an astronaut to the `assignedAstronauts` array or tells the user there are no spots left.

## Step 3

Complete the `MissionControl` class, which should do the following:

- Prompt the user to input the number of astronauts and spacecraft.
- Create arrays to store astronaut and spacecraft instances based on user input.
- Loop through the `astronaut` array and prompt the user to input astronaut details (first name, last name, skills).
- Loop through the `spacecraft` array and prompt the user to input spacecraft details (name, capacity).

Implement a crew assignment process:

- Loop through each spacecraft and assign available astronauts based on their skills and spacecraft capacity.
Display the assigned crew members for each spacecraft.
Requirements:

Use character manipulation to generate astronaut IDs based on the specified formula.
Implement separate classes for Astronaut, Spacecraft, and the Main application.
Handle astronaut assignment based on skills and spacecraft capacity.
Display the assigned crew members for each spacecraft.

Hints:

- Utilize the substring() method to extract the required characters from the first and last names.
- Use nested loops and conditional statements to iterate through astronauts and spacecraft, making assignments.

{Submit 1 of 2|assessment}(code-output-compare-3847210603)

{Submit 2 of 2|assessment}(test-3455788452)
