# 8-4 Spacecraft Management

We've got a new problem. We have so many spacecraft it is getting tough to keep track of them all. As such, we need some software to keep track of them and a few things about them. This is kind of an extension of 6.3, but now we will be able to have more than one craft and there are some other complexities. Feel free to reuse pieces of your old code.

## Step 1

Complete the `Spacecraft` class with the following attributes and methods:

1. Attributes:

- `name` - The name of the spacecraft.
- `fuelCapacity` - The maximum fuel capacity of the spacecraft (in liters).
- `currentFuel` - The current fuel level of the spacecraft (in liters).

1. Methods:

- A constructor that accepts `name` and `fuelCapacity` as parameters and initializes the `currentFuel` to `0`.
- A method named `refuel` that accepts a parameter `fuelAmount` (in liters) and adds the `fuelAmount` to the `currentFuel`.
  - It should not allow the `currentFuel` to exceed the `fuelCapacity`.
- A method named `launch` that simulates the launch of the spacecraft. It should check if there's enough fuel for the launch (minimum 100 liters) and then deduct 95% of the available fuel for a launch during the launch from `currentFuel`.
  - Display an error message if there's not enough fuel.
- A method named `getFuelLevel` that returns the current fuel level of the spacecraft.

## Step 2

Complete the `SpacecraftTest` class to test the `Spacecraft` class, which allows users to interact with spacecraft:

1. Display a welcome message and instructions for the user.
2. Create a menu with the following options:
   a. Create a new spacecraft (Prompt the user to enter spacecraft name and fuel capacity). MAXIMUM OF 10 CRAFTS.
   b. Refuel a spacecraft (Prompt the user to select a spacecraft and enter the amount of fuel to refuel).
   c. Launch a spacecraft (Prompt the user to select a spacecraft for launch).
   d. Check fuel level (Prompt the user to select a spacecraft to check its current fuel level).
   e. Quit (Exit the program).

3. Display appropriate messages for each action, such as successful refueling, successful launch, fuel level check, etc.
4. Ensure proper validation for user inputs (e.g., not allowing negative fuel amounts or selecting non-existing spacecraft).
