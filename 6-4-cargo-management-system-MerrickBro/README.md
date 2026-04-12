# 6-4 Cargo Management System

Our cargo transportation system is becoming a big money maker, but we need a tool to help prospective clients estimate their costs. We need you to write that software so that our customers can know what to expect before they actually try to ship something to prevent sticker shock. This program is broken into two classes represented by the two steps below.

## Step 1

The `SpaceCargo` class should have the following features:

### Instance Variables

- `cargoName`: A String representing the name of the cargo.
- `cargoWeight`: A double representing the weight of the cargo in tons.
- `cargoDestination`: A String representing the destination moon or planet for the cargo.

### Constructor

The class should have a constructor that takes three arguments: `name`, `weight`, and `destination`. It initializes the cargo with the provided details.

### Methods

- **`calculateShippingCost()`**: A method that calculates the shipping cost for the cargo based on its weight and destination. Assume that the shipping cost per ton is $1,000 regardless of which moon or planet for now.

- **`details()`**: Method to return a string representation of the cargo's details (e.g., `"Cargo Name: Food Supplies, Weight: 10.5 tons, Destination: Mars"`).

## Step 2

Design a program in the `CargoManager` class that interacts with the user to estimate cargo expenses. The program should have the following features:

1. Prompt the user to enter the details of the cargo: name, weight, and destination planet or moon.

2. Display a menu with the following options:
   - `[1] Calculate Shipping Cost`
   - `[2] Display Cargo Details`
   - `[3] Exit`

3. Implement a loop that allows the user to select options from the menu. For each selected option, use the appropriate methods from the `SpaceCargo` class to perform the desired operation.

4. Continue the loop until the user chooses to exit (`[3]`).

5. When the user decides to exit, display a final message thanking the user for using the Cargo Management System.

---

## Notes

- Ensure to handle invalid inputs gracefully and provide appropriate error messages.
- You may use loops to allow the user to perform multiple operations until they choose to exit the program.

May your cargo voyages be smooth and prosperous! 🚀🌌
