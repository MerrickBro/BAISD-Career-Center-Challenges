# Space Craft Management System

This challenge is significantly longer than some of the previous challenges, but it is not any harder. 

We're going to have you start helping with some of our rocket inventory. We need an application that allows us to keep track of our rockets, how many astronauts they can hold/how many are on board, how much fuel they can hold/how much fuel is on board, and the ability to launch them with a destination. This all needs to be wrapped up into one nice application split between two classes outlined in Step 1 and Step 2 below so that we can incorporate it into our main software suite later.

## Step 1:
Write a class named `SpaceCraft` that represents a space exploration vessel. The class should have the following features:

### Instance variables:
- `craftName`: A String representing the name of the spacecraft.
- `crewCapacity`: An integer representing the maximum number of crew members the spacecraft can hold.
- `currentCrew`: An integer representing the current number of crew members on board.
- `fuelCapacity`: A double representing the maximum fuel capacity of the spacecraft in liters.
- `currentFuel`: A double representing the current fuel level in liters.

### Constructor:
The class should have a constructor that takes three arguments: `craftName`, `crewCapacity`, and `fuelCapacity`. Initialize the `currentCrew` and `currentFuel` to `0`.

### Methods:
- **`boardCrew(memberCount)`**: A method that takes an integer value `memberCount` and tries to board that many crew members on the spacecraft. If there is enough capacity, update the `currentCrew` and return true. Otherwise, return false.

- **`refuel(amount)`**: A method that takes a double value `amount` representing the fuel in liters to be added. The method should update the `currentFuel`, ensuring it does not exceed the `fuelCapacity`.

- **`launch(destination)`**: A method that takes a String `destination` and simulates launching the spacecraft. It should check if there are crew members on board and enough fuel for the journey. If both conditions are met, print a success message and deduct the fuel used for the journey. Otherwise, print an error message indicating the reason for failure.

## Step 2:
Demonstrate the `SpaceCraft` class in a program that allows the user to perform the following operations:

- Create a new spacecraft by providing a name, crew capacity, and fuel capacity.
- Board crew members onto the spacecraft.
- Refuel the spacecraft.
- Launch the spacecraft to a specified destination.

Here is a sample run of the program:

Welcome to Space Craft Management System! Enter spacecraft name: Star Voyager [Enter] Enter crew capacity: 5 [Enter] Enter fuel capacity (in liters): 2000.0 [Enter] Spacecraft 'Star Voyager' created successfully.

Available operations:

Board Crew
Refuel
Launch
Exit
Enter your choice: 1 [Enter] Enter the number of crew members to board: 4 [Enter] Crew boarded successfully. Current crew count: 4

Available operations:

Board Crew
Refuel
Launch
Exit
Enter your choice: 1 [Enter] Enter the number of crew members to board: 2 [Enter] Boarding failed. Insufficient capacity. Current crew count: 4

Available operations:

Board Crew
Refuel
Launch
Exit
Enter your choice: 2 [Enter] Enter the amount of fuel to refuel (in liters): 500.0 [Enter] Spacecraft refueled. Current fuel level: 500.0 liters

Available operations:

Board Crew
Refuel
Launch
Exit
Enter your choice: 3 [Enter] Enter the destination: Mars [Enter] Spacecraft 'Star Voyager' successfully launched to Mars!

Available operations:

Board Crew
Refuel
Launch
Exit
Enter your choice: 4 [Enter] Goodbye!


**Note**: Ensure to handle invalid input gracefully and provide appropriate error messages. You may use loops to allow the user to perform multiple operations until they choose to exit the program. Happy space exploration! 🚀🌌
