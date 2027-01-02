# BAISD Career Center Challenges

These are all of my BAISD Career Center challenges that I could pull.

## Challenges

Click on any challenge to expand and view the details.

<details>
  <summary>2-2 Star Pattern</summary>

# 2-2 Star Pattern

Our astronauts need cool ASCII patterns to look at while in space.

Show us that you can make a cool star pattern like the one below using multiple println statements:

```java
       *
      ***
  ***********
    *******
   **** ****
  **       **
```

</details>

<details>
  <summary>2-3 Engine Test</summary>

# 2-3 Engine Test

We need your help to figure out how much fuel our different engines need for our engine tests based on time.
In order to calculate this, we will use the following equation where fuel is measured in kilograms:

`fuelRequired = fuelPerSecond * burnTime`

Write a program that asks the user for the fuel per second that the engine uses at full thrust and the duration of the burn.
It should calculate the amount of fuel required for the test.
Make sure that the program closes after the calculation is complete.

Things you will need to pass the tests:

- Prompt 1: "How many kilograms of fuel does the engine use per second?"
- Prompt 2: "For how many seconds will the engine be on?"
- Formula: `fuelRequired = fuelPerSecond * burnTime`
- Output: "You need `[fuelRequired]` kilograms of fuel."

</details>

<details>
  <summary>2-4 Fuel Mixer</summary>

# 2-4 Fuel Mixer

In the last challenge, we needed you to figure out how much fuel we needed, but we are doing some additional calculations behind the scenes that we now need your help to automate.

Now that we know how much fuel (Kerosene) we need for our test, we need you to figure out how much liquid oxidizer (LOX) is needed per kilogram of fuel and how much the total propellant, "Rocket Propellant 1" (RP-1) weighs.

Every kilogram of kerosene requires 2.56 kilograms of LOX to create the RP-1 mixture for our rockets. Make sure that you use a constant for the ratio value named "LOX_RECIPE."

Write a program that accepts an input for how much fuel we need for a test and then gives us a value for how much LOX we need and what the total weight of the propellant is once mixed.

Things you will need to pass the tests:

- Prompt 1: "How many kilograms of fuel are needed for the test?"
- Formula 1: `LOX = fuel * 2.56`
- Formula 2: `RP1 = LOX + fuel`
- Output 1: "You need `[LOX]` kilograms of oxidizer for `[fuel]` kilograms of fuel."
- Output 2: "The total weight of RP-1 required is `[RP1]` kilograms."

</details>

<details>
  <summary>3-1 BMI Calculator</summary>

# 3-1 BMI Calculator

We need to make sure that our astronauts are in excellent shape before they go into space. Every extra pound that they weigh costs us an extra $10,000 to get them to space.

We need you to write a program that helps us to calculate their body mass index (BMI). We cannot fault them for their weight in pounds since taller people just weigh more. What we can do is make sure that we are sending up healthy astronauts and BMI allows us to do just that.

To calculate a person's BMI, use the following formula:
`bmi = weight * 703/(height * height)`

For this challenge, height should be measured in inches and weight in pounds. Your program should tell us if a person is overweight (bmi over 25), underweight (bmi under 18.5), or if their bmi is normal (bmi between 18.5 and 25).

Things you will need to pass the tests:

- Intro Text: "This program will calculate an astronaut's BMI."
- Prompt 1: "Enter the astronaut's weight, in pounds: "
- Prompt 2: "Enter the astronaut's height, in inches: "
- Formula 1: `bmi = weight * 703/(height * height)`
- Output 1: "The astronaut's BMI is `[bmi]`."
- Output 2 (if underweight): "The astronaut is underweight."
- Output 2 (if overweight): "The astronaut is overweight."
- Output 2 (if ideal): "The astronaut's weight is optimal."

</details>

<details>
  <summary>3-2 Time Calculator</summary>

# 3-2 Time Calculator

Our software currently tells us how long we need to turn our engines on in seconds. That is great, but it is not very easy for our astronauts to work with while in space. We need you to write a program that converts seconds to minutes, hours, and days.

Write a program that asks the user to enter a number of seconds and responds with how many days, hours, minutes, and seconds that is (including 0 if applicable).

Hints:

- There are 60 seconds in a minute. If the number of seconds entered by the user is greater than or equal to 60, the program should display the number of minutes in that many seconds.
- There are 3,600 seconds in an hour. If the number of seconds entered by the user is greater than or equal to 3,600, the program should display the number of hours in that many seconds.
- There are 86,400 seconds in a day. If the number of seconds entered by the user is greater than or equal to 86,400, the program should display the number of days in that many seconds.

Things you need to pass the tests:

- Input 1: "Enter the number of seconds for this burn."
- Formula 1: `[Days] - seconds/86400`
- Formula 2: `[Hours] - seconds/3600`
- Formula 3: `[Minutes] - seconds/60`
- Output: "Burn for `[days]` day(s), `[hours]` hour(s), `[minutes]` minute(s), `[seconds]` second(s)."

</details>

<details>
  <summary>3-4 Astronaut Scoring</summary>

# 3-4 Astronaut Scoring

We need to figure out who is going to captain the ship and the best way to do that is through scoring. We have figured out the scoring system, but we want to have software that ranks the astronauts once we put their scores in.

Please create a program that asks for the names of three astronauts and their score out of 100 on the astronaut exam. The program should display the names of the three astronauts ranked from highest to lowest.

Things you need to pass the tests:

- Input 1: "Enter the first astronaut's name: "
- Input 2: "Enter the first astronaut's score: "
- Input 3: "Enter the second astronaut's name: "
- Input 4: "Enter the second astronaut's score: "
- Input 5: "Enter the third astronaut's name: "
- Input 6: "Enter the third astronaut's score: "
- Output 1: "Highest score: `[astronaut(x)]`"
- Output 2: "Second highest score: `[astronaut(y)]`"
- Output 3: "Third highest score: `[astronaut(z)]`"

</details>

<details>
  <summary>4-1 Rocket Speed</summary>

# 4-1 Rocket Speed

It is now time to get familiar with some basic physics. The first thing we need you to do is a simple calculation for how long we need to do a burn in order to get to the correct speed.

Our fully loaded rocket doubles its speed every second starting at 100m/s. We need you to write a program that calculates the speed that the rocket is traveling at based on how many seconds we input as a potential burn. The output should be displayed in km/s. The output should also provide us with a chart to show us the speed after different numbers of seconds in case we set our initial estimate too high.

Example:

| Seconds   | Speed    |
|---------  |----------|
| 1 second  | .1km/s   |
| 2 seconds | .2km/s   |
| 3 seconds | .4km/s   |
| 4 seconds | .8km/s   |
| 5 seconds | 1.6km/s  |

We also want to make sure that nobody tries to put in a negative value or any non-number characters. Please make sure that you include input validation to prevent them from doing that.

Things you need to pass the tests:

- Prompt 1: "How many seconds is the burn?"
- Prompt 2(for invalid input only): "The number of seconds must be at least 1."
- Prompt 2(continued on a new line): "How many seconds is the burn?"
- Output 1: "Seconds``[tab]``Total Speed``[new line]`"
- Output 2: "`[seconds elapsed]``[tab]``[tab]``[current speed]`km/s``[new line]`"
- Output 3: "Final speed:``[tab]``[final speed]`km/s``[new line]`"

Hint: The starting speed given is measured in meters per second, but the outputs are measured in kilometers per second.

</details>

<details>
  <summary>4-2 Letter Counter</summary>

# 4-2 Letter Counter

We need you to help us write a piece of software to count the number of letters in our astronaut's names. We know, "What does this have to do with space", right? We are not entirely sure either. Our boss asked for this one and we're just going to roll with it even though it's a strange request. Between us and the wall, we think he's confused astrology for astronomy and is trying to figure out if Mercury is in Gatorade with all these letters.

Anyway, please write a program that asks the user to enter an astronaut's name and then asks the user to enter the character that they want counted. The program should then display the number of times that character appears in the astronaut's name. Names may be entered in all lower case, mixed case, or all upper case and the letter being checked may be entered in either case as well. We suggest you convert one, the other, or both into uniform case to make this much easier.

Things you need to pass the tests:

> Input 1 - "Please enter the name of the astronaut."
> Input 2 - "Please enter the letter you want counted."
> Output 1 - "The letter `[letter]` appears `[number]` time(s) in `[astronautsName]`."

You may notice, the amount of instructions you receive in your code will start to drop off now. This is intentional. We wand software engineers, not code monkeys. This is the last time there will be mention of exiting your code safely, but you will be expected to do it forever. We also won't be telling you what variables to create anymore. Finally, this will be the last mention of instruction reduction. Every problem moving forward has many potential solutions, and we don't want to box you in.

</details>

<details>
  <summary>4-3 File Letter Counter</summary>

# 4-3 File Letter Counter

Our boss wants to be able to access astronaut names from individual files now. We told him that this was not going to help get us to space, but he insists that he needs the stars to align in our favor. Typical Scorpio (HUH?). Anyway, listen, you don't need to worry about creating those files or anything for right now. He already has them, but he wants to be able to open them using your software. Opening files will come in handy later.

Please write a program that asks the user to enter the name of a file, and then asks the user to enter a character. The program should count and display the number of times that the letter appears in the file (just like last time). The files are already provided and are named "Astronaut'[x]'.txt."

You can recycle a lot of code from the last assignment. This type of change to add functionality to an old piece of software is referred to as "iterative design", and it is how most engineering, including software and aerospace works. Everyone is iterating everything all the time. Don't feel bad if your code is basic at first. Windows was written one line at a time (Beautiful).

Things you need to pass the tests:
Input 1 - "Please enter the name of the file."
Input 2 - "Enter a letter that you want counted."
Output 1 - "The letter `[letter]` appears `[number]` times in that file."

</details>

<details>
  <summary>4-4 Star Field Generator</summary>

# 4-4 Star Field Generator

The boss now understands the difference between astronomy and astrology. We want to make a simple representation of space time for him now. He doesn't believe that the two are connected. We need a program that generates a grid of the letter "X." We'll then take that grid, print it, and use it to demonstrate how to warp the fabric of space so we can travel much further. You are going to make this piece of software.

The program should ask the user to enter a number between 1 and 15 and then display a box made of "X's" that is as wide and tall as the user entered.
In order to make it look nicer, put a space **after** each "X."

If the user enters 5, the box should look like this:

```java
X X X X X
X X X X X
X X X X X
X X X X X
X X X X X
```

If the user enters 8, the box should look like this:

```java
X X X X X X X X
X X X X X X X X
X X X X X X X X
X X X X X X X X
X X X X X X X X
X X X X X X X X
X X X X X X X X
X X X X X X X X
```

Things you will need to pass the tests:

> Input 1 - "How big do you want the star field to be? (1-15)"
> Output Error 1.1 - "Sorry, that's an invalid number."
> Output Error 1.2 - "How big do you want the star field to be? (1-15)"
> Output - A grid made of the letter "X" as seen above.

</details>

<details>
  <summary>5-1 Landing Zone Calculator</summary>

# 5-1 Landing Zone Calculator

We need some help calculating some landing zones. Our rockets are going up and just coming down wherever. We're really worried that one is going to land on someone. We need you to write a program that asks the user to enter the width and length apart that rockets have landed in feet, centered on the launch pad.  The program should then calculate the area that we need to ensure is clear so that no rockets land on anyone.

The program should use the following methods which have not been written.

- **getLength** - This method should ask the user to enter the length of the landing zone in feet and then return that value as a double.
- **getWidth** - This method should ask the user to enter the width of the landing zone in feet and then return that value as a double.
- **getArea** - This method should accept the landing zone's length and width as arguments and then return the total area for the landing zone.
- **displayData** - This method should accept the landing zone's length, width, and area as arguments. It should then display and incorporate them into an appropriate message on the screen.

Things you will need to pass the tests:

> Input 1 - "Enter the landing zone's length in feet:"
> Input 2 - "Enter the landing zone's width in feet:"
> Area Calculation - `[area] = [length] * [width]`
> Output 1 - "The Landing zone's dimensions are as follows:
> Length  = `[length]`
> Width = `[width]`
> Area = `[area]`

</details>

<details>
  <summary>5-2 G-Force Test</summary>

# 5-2 G-Force Test

We need to figure out how many G's our astronauts can handle and apply a grade of, "Excel, Pass, or Fail" depending on what those scores are when we put them in the centrifuge. Write a program that asks the user to enter the G's applied when the astronaut candidate passes out. The program should display a grade for each test. It should then get the average score and display it in G's and give a total grade.

If somehow, the astronaut makes it past 9.0 G's, the centrifuge should shut down automatically as it is dangerous for the astronaut to endure more than 9.0 G's and you should output a warning notification so that our staff can correct the problem.

Use the following methods in the program.

- calcAverage - This method should accept the five scores as arguments and return the average of the scores.
- determineGrade - This method should accept a score as an argument and return a grade for the score based on the following score:

| Score    | Grade    |
|--------- |----------|
| Over 9.1 | Warning  |
| 6.1-9.0  | Excel    |
| 3.1-6.0  | Pass     |
| 1.0-3.0  | Fail     |

Things you will need to pass the tests:

> Input 1 - "Enter the first score: "
> Input 2 - "Enter the second score: "
> Input 3 - "Enter the third score: "
> Input 4 - "Enter the fourth score: "
> Input 5 - "Enter the fifth score: "
> Output 1 - "Here are the grades and the average:
> Score 1: `[grade1]`
> Score 2: `[grade2]`
> Score 3: `[grade3]`
> Score 4: `[grade4]`
> Score 5: `[grade5]`
> Average score: `[averageScore]`
> Average Grade: `[averageGrade]`

All calculations should round to the second decimal.

</details>

<details>
  <summary>5-3 Conversion Program</summary>

# 5-3 Conversion Program

We've been working on a project with the Europeans to do some mining on the moon. There's just one problem: they use the Metric system. We need a way to quickly convert between their measurements and our measurements.

The program should ask the user to enter a distance in meters. Once the user has entered the distance the program should display the following menu of options for conversion:
>
> 1. Convert to kilometers
> 2. Convert to inches
> 3. Convert to feet
> 4. Quit the program

The program should then convert the distance to kilometers, inches, or feet depending on the user's selection. Here are the specific requirements.

- Write a double returning method named calcKilometers, which accepts the number of meters as an argument. The method should return the argument converted to kilometers Convert the meters to kilometers using the following formula:
  `kilometers = meters * 0.001`

- Write a double returning method named calcInches, which accepts the number of meters as an argument. The method should return the argument converted to inches. Convert the meters to inches using the following formula:
  `inches = meters * 39.37`

- Write a double returning method named calcFeet, which accepts the number of meters as an argument. The method should return the argument converted to feet. Convert the meters to feet using the following formula:
  `feet = meters * 3.281`

- Write a void returning method named menu that displays the menu of the selections. This method should not accept any arguments.

- The program should continue to display the menu until the user enters 4 to quit the program using a loop.

- If the user selects an invalid choice from the menu, the program should display an error message that reads:

> Invalid selection. Enter your choice:

Here is an example session with the program, using console input. The user's input is indicated as (1).

> Enter a distance in meters: `[500]`
>
> 1. Convert to kilometers
> 2. Convert to inches
> 3. Convert to feet
> 4. Quit the program
>
> Enter your choice: `[1]`
> 500 meters is 0.5 kilometers.
>
> 1. Convert to kilometers
> 2. Convert to inches
> 3. Convert to feet
> 4. Quit the program
>
> Enter your choice: `[3]`
> 500 meters is 1640.5 feet
>
> 1. Convert to kilometers
> 2. Convert to inches
> 3. Convert to feet
> 4. Quit the program
>
> Enter your choice: `[4]`
> Thank you. Have a nice day!

Things you need to pass the tests:
> Request 1 - "Enter a distance in meters: "
> Request 2 - "Enter your choice: "
> Request Invalid - "Invalid selection. Enter your choice: "
> When quit - "Thank you. Have a nice day!"
> Output for km - "`[meters]` meters is `[kilometers]` kilometers."
> Output for in - "`[meters]` meters is `[inches]` inches."
> Output for ft - "`[meters]` meters is `[feet]` feet."
> Prompt 1-1 - "1. Convert to kilometers"
> Prompt 1-2 - "2. Convert to inches"
> Prompt 1-3 - "3. Convert to feet"
> Prompt 1-4 - "4. Quit the program"

</details>

<details>
  <summary>5-4 Current Speed Calculator</summary>

# 5-4 Current Speed Calculator

Speedometers aren't really a thing in space. There are no wheels rolling on the ground to spin a wheel to tell you how fast you are going. Speed is calculated based on estimated movement. We need a way for astronauts to determine their current speed based on their rate of increase, how long they have to go until they are at the correct speed, and target speed. The formula to determine this is as follows:

`currentSpeed = (targetSpeed)/(1 + rateOfIncrease)^numberOfMinutes`

Write a method named calcCurrentSpeed that performs this calculation. The method should accept the target speed in kilometers, percent increase per minute, and number of minutes as arguments. It should return the current speed of the spacecraft in kilometers. Demonstrate the method in a program that lets our astronauts experiment with different values for the formula's terms.

Things you need to pass the tests:

> Input 1 - Enter target speed:
> Input 2 - Rate of speed increase per minute:
> Input 3 - Minutes until target speed achieved:
> Formula - `current = target / (1 + rate)^minutes)`
> Output - Current speed: `[current]`(be sure to include 2 decimal places and commas)

</details>

<details>
  <summary>6-1 Astronaut Information</summary>

# 6-1 Astronaut Information

HR needs an application to store some personal information about our astronauts in case we need to get in touch with them.

## AstronautBuilder Class

Design a class named `AstronautBuilder` that will hold the following personal data about our astronauts: name, age, address, and phone number. Write appropriate accessor and mutator methods to store and retrieve the information sent from `AstronautInfo` and from the automated test class.

### Methods you need in AstronautBuilder to pass the tests

- **setName** - Sets the name of the astronaut object.
- **setAge** - Sets the age of the astronaut object.
- **setAddress** - Sets the address of the astronaut object.
- **setPhone** - Sets the phone number of the astronaut object.
- **getName** - Retrieves the name of the astronaut object.
- **getAge** - Retrieves the age of the astronaut object.
- **getAddress** - Retrieves the address of the astronaut object.
- **getPhone** - Retrieves the phone number of the astronaut object.

</details>

<details>
  <summary>6-2 Landing Zone</summary>

# 6-2 Landing Zone

OSHA has brought it to our attention that landing zones should be circles, not rectangles. As such, you are tasked with building a circle-based landing zone application.

## LZBuilder Class

Your `LZBuilder` class should have the following:

- A `double` field named `radius`
- A `final double` field named `pi` with the value `3.14159`
- A constructor that accepts a value for `radius` and creates a circular landing zone object.
- A second constructor that accepts no arguments and creates a circular landing zone object with a default radius of `0.0`. -= But why?? =-
- A method named `setRadius` to set the radius of a circular landing zone object.
- A method named `getRadius` to retrieve the radius of a circular landing zone object.
- A method named `getArea` to calculate the area of a circular landing zone object.
  - Formula: `area = PI * radius * radius`
- A method named `getDiameter` to calculate the diameter of the circular landing zone object.
  - Formula: `diameter = radius * 2`
- A method named `getCircumference` to calculate the circumference of the circular landing zone object.
  - Formula: `circumference = 2 * PI * radius`

## LandingZone Class

This is a class provided for testing your `LZBuilder` implementation. It prompts the user for a radius, creates a landing zone object, and displays the area, diameter, and circumference. Assume this class is correct as it mirrors our tests.

</details>

<details>
  <summary>6-3 Space Craft Builder</summary>

# 6-3 Space Craft Builder

This challenge is significantly longer than some of the previous challenges, but it is not any harder.

We're going to have you start helping with some of our rocket inventory. We need an application that allows us to keep track of our rockets, how many astronauts they can hold/how many are on board, how much fuel they can hold/how much fuel is on board, and the ability to launch them with a destination. This all needs to be wrapped up into one nice application split between two classes outlined in Step 1 and Step 2 below so that we can incorporate it into our main software suite later.

## Step 1

Write a class named `SpaceCraft` that represents a space exploration vessel. The class should have the following features:

### Instance variables

- `craftName`: A String representing the name of the spacecraft.
- `crewCapacity`: An integer representing the maximum number of crew members the spacecraft can hold.
- `currentCrew`: An integer representing the current number of crew members on board.
- `fuelCapacity`: A double representing the maximum fuel capacity of the spacecraft in liters.
- `currentFuel`: A double representing the current fuel level in liters.

### Constructor

The class should have a constructor that takes three arguments: `craftName`, `crewCapacity`, and `fuelCapacity`. Initialize the `currentCrew` and `currentFuel` to `0`.

### Methods

- **`boardCrew(memberCount)`**: A method that takes an integer value `memberCount` and tries to board that many crew members on the spacecraft. If there is enough capacity, update the `currentCrew` and return true. Otherwise, return false.

- **`refuel(amount)`**: A method that takes a double value `amount` representing the fuel in liters to be added. The method should update the `currentFuel`, ensuring it does not exceed the `fuelCapacity`.

- **`launch(destination)`**: A method that takes a String `destination` and simulates launching the spacecraft. It should check if there are crew members on board and enough fuel for the journey. If both conditions are met, print a success message and deduct the fuel used for the journey. Otherwise, print an error message indicating the reason for failure.

## Step 2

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

</details>

<details>
  <summary>6-4 Cargo Management System</summary>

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

</details>

<details>
  <summary>7-1 Astronaut Payroll</summary>

# 7-1 Astronaut Payroll

Believe it or not, "astronaut" is a job title. Just like any other job, our astronauts need to get paid. We need your help making a payroll application to ensure that they get paid. Weirdly, despite being in space for 24 hours a day, we only pay them hourly for the hours that they are actually "working."

We need you to complete the class in `Payroll.java` as `Payroll` that uses the following arrays as fields:

## Step 1

In the `Payroll` class, create the following:

- `astronautID`: An array of seven integers to hold astronaut identification numbers. The array should be initialized with the following numbers:
  - `5658845`, `4520125`, `7895122`, `8777541`, `8451277`, `1302850`, `7580489`
  
- `hours`: An array of seven integers to hold the number of hours worked by each astronaut.
- `payRate`: An array of seven doubles to hold each astronaut's hourly pay rate.
- `wages`: An array of seven doubles to hold each astronaut's gross wage.

The class should relate the data in each array through the subscripts. For example, the number in `hours` sub 0 should be the number of hours worked by the astronaut whose identification number is stored in `astronautId` sub 0. That same astronaut's pay rate should be stored in `payRate` sub 0.

In addition to the appropriate accessor and mutator methods, the class should have a method that accepts an astronaut's identification number as an argument and returns the gross pay for that astronaut.

## Step 2

Demonstrate the class in `AstronautAccounting.java` by prompting the user to input hours and pay rate for each astronaut. After entering the data, display each astronaut's ID and gross pay.

## Input Validation

- Do not accept negative values for hours.
- Do not accept pay rates lower than $15.00 per hour.

</details>

<details>
  <summary>7-2 Communications Authenticator</summary>

# 7-2 Communications Authenticator

We have been having an issue with our communications from ground control to the astronauts being intercepted by our competitors and spies from Agrabah trying to use our technology to make their flying carpets go orbital. To ensure secure communication, we need your help completing the security authentication system.

## Step 1

Complete the `SecurityAuthenticator` class. This class should have one integer array and one method:

- The integer array should be named `valid` and contain the following values:
  - 5658845, 4520125, 7895122, 8777541, 8451277, 1302850, 8080152, 4562555, 5552012, 5050552, 7825877, 1250255, 1005231, 6545231, 3852085, 7576651, 7881200, 4581002

- The method should be named `isValid` and have one integer parameter for the user's input to be validated. The method should take that input and compare it to each of the elements within the `valid` array using a sequential search. If there is a match, `isValid` should return `true`; otherwise, it should return `false`.

## Step 2

Complete the `CommunicationsPanel` class. This class is for the user to interact with. It should do the following things in order:

1. Create a `SecurityAuthenticator` object named `authenticator`.
2. Ask the user to "Enter your security authentication number: " and get the input.
3. Use the `isValid` method from the `authenticator` object to validate whether the number is valid or not:
   - If it is, let the user know "That's a valid security authentication number."
   - If it isn't, let the user know "That's an INVALID security authentication number."
4. Exit the program.

By completing these two steps, you'll help us ensure that sensitive data is kept secure from prying eyes.

Thank you for your help in keeping our communications secure!

</details>

<details>
  <summary>7-3 Astronaut Entrance Exam</summary>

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

</details>

<details>
  <summary>7-4 Applicant Fitness Tracker</summary>

# 7-4 Applicant Fitness Tracker

Thank you for your help with that multiple choice test. Unfortunately, too many people passed. So now, we need a simple gauge of their physical fitness.

## Task Overview

We're going to get a dump of all the steps that an applicant has taken over the past year. This data will be provided in the form of a text file, with each line representing a new day. That means the file will have 365 lines, each holding just one integer. We've included a sample file for you called `steps.txt`. This file contains data from one of the interns, so the steps are quite low, but it's good enough for testing.

Your task is to build software that will eventually be used with all applicant information.

## Requirements

1. **File Input and Reading**:
   - Create a method named `fileOpener` that accepts a filename to open and reads the data.
   - Each line in the file represents a day and contains an integer (number of steps taken).

2. **Calculate Steps**:
   - Create another method named `calculateSteps` that contains a loop to step through each day of the year.
   - Calculate the average number of steps taken for each month (January through December).

3. **Return and Display Results**:
   - The `calculateSteps` method should return a formatted string, with each month's average displayed on a new line.
   - The output should look like this for the included sample file:

Average steps for January: 5246.10 Average steps for February: 4851.86 Average steps for March: 5777.61 Average steps for April: 5802.13 Average steps for May: 4711.55 Average steps for June: 4792.33 Average steps for July: 5638.23 Average steps for August: 5759.65 Average steps for September: 6114.57 Average steps for October: 5411.03 Average steps for November: 4268.80 Average steps for December: 5138.06

1. **Hint**:

- January has 31 days (so lines 1 through 31 are part of January).
- February has 28 days (lines 32 through 60).
- Follow this pattern for the rest of the months until you reach line 365.

## Testing

We will test your code with other step files containing data from the applicants. Please ensure that your program works correctly with the sample file (`steps.txt`) and can handle a full year of step data (365 days).

</details>

<details>
  <summary>8-1 Planet Explorer</summary>

# 8-1 Planet Explorer

Exciting news! We've planned a new mission called "Planet Explorer." The mission aims to send an advanced spacecraft named `AstroProbe` to explore several planets and gather invaluable data about our solar system.

The `AstroProbe` is equipped with cutting-edge technology, including a highly sensitive sensor array and a sophisticated communication system to relay data back to Earth. The success of the mission depends on the accuracy and reliability of these systems.

We are pretty close to our launch date, but have encountered a unique challenge. We've discovered an extraterrestrial artifact, a mysterious orb known as the "Stellar Enigma," which possesses an extraordinary ability to enhance sensor capabilities and communication range.

To leverage this new technology for the Planet Explorer mission, the craft team want to create a new spacecraft named `CosmicVoyager.` It incorporates the Stellar Enigma's technology and combines it with the core systems of the `AstroProbe.`

To ensure the seamless integration of the alien technology, we need your assistance in creating a Java program with two classes: `SpaceMission` and `MissionCloner`.

## Step 1 - SpaceMission Class

The `SpaceMission` class should have the following attributes:

- `missionName:` A String representing the name of the space mission.
- `spacecraftModel:` A String representing the model of the spacecraft.
- `sensorArray:` A boolean value indicating the presence of an advanced sensor array.
- `communicationSystem:` A boolean value indicating the presence of an enhanced communication system.

The `SpaceMission` class should also have the following methods:

- A parameterized constructor that takes in the mission name, spacecraft model, and two boolean values representing the presence of the sensor array and communication system.
- A copy constructor that accepts a reference to another `SpaceMission` object and creates a copy of it.

## Step 2 - MissionCloner Class

The `MissionCloner` class should contain the main method, serving as the entry point to the program. Inside the main method, you need to:

- Create a `SpaceMission` object named `astroProbeMission` with the mission name "Planet Explorer," spacecraft model "AstroProbe," an advanced sensor array (true), and an enhanced communication system (true).
- Create another `SpaceMission` object named `cosmicVoyagerMission` as a copy of the `astroProbeMission` space mission using the copy constructor.
- Display the details of both space missions, including the mission name, spacecraft model, presence of the sensor array, and presence of the enhanced communication system.

To be successful on this challenge, you need to implement the `SpaceMission` class with its attributes and methods, as well as the `MissionCloner` class to create and display the space missions. The copy constructor should correctly create a new `SpaceMission` object with the same mission name, spacecraft model, and technology presence as the original mission.

As the scientists at USI work diligently to unlock the secrets of the universe using the enigmatic Stellar Enigma, they rely on your programming expertise to ensure that the `CosmicVoyager` remains a beacon of exploration and discovery in the depths of space.

</details>

<details>
  <summary>8-2 Moon Land</summary>

# 8-2 Moon Land

Crazy story, we won a contract with the UN to acquire some of the land on the moon. That's right, this problem has nothing to do with actually landing on the moon, we just get some of it. Problem is, some of the land on the moon is already claimed, and our claims have to total the same amount as the other contractors get meaning we have to do some calculations to find new pieces of land that we can claim for ourselves based on what has already been claimed.

![LandTractUML](8-2-moon-land-MerrickBro/LandTractUML.jpg)

## Step 1

Complete the `LandTract` class with two attributes, one for `length` and one for `width`. The class should also have an `equals` method, an `area` method, and a `toString` method. Use the `LandTractUML.jpg` file for more details about what this class should look like.

## Step 2

Complete the `LandCompare` class to demonstrate a program that asks the user to enter the dimensions for our proposed tract of land and the dimensions of a competitor's piece of land. Then use those dimensions to create and compare the two tracts of land. Finally, create an output using the methods from `LandTract` to display the area of each tract of land and then indicate whether the tracts are of equal size. When comparing two tracts of land, the area of the two tracts is what you should be comparing.

</details>

<details>
  <summary>8-3 Spacecraft Comparison</summary>

# 8-3 Spacecraft Comparison

Remember how we had you make a mission cloner a couple challenges ago? Well now we need a way to verify that two different spacecraft objects are the same.

Complete the `Spacecraft.java` file. This class builds representations of spacecraft objects that we will use for upcoming missions. The class should have the following features:

Attributes:

- String field named `spacecraftName` to store the name of the spacecraft.
- double field named `payloadCapacity` to store the payload capacity of the spacecraft in kilograms.

Constructors:
-A constructor that accepts the `spacecraftName` and `payloadCapacity` as arguments to initialize the fields.

Getter and Setter methods for each field:

- `getSpacecraftName` and `setSpacecraftName` methods to get and set the spacecraft's name.
- `getPayloadCapacity` and `setPayloadCapacity` methods to get and set the spacecraft's payload capacity.

Additional Methods:

- A `toString` method that returns a string representation of the spacecraft, including its name and payload capacity.
- An `equals` method that checks if two spacecraft objects are equal based on their name and payload capacity.
- A `greaterThan` method that accepts another `Spacecraft` object as an argument. If the calling object's payload capacity is greater than the argument's payload capacity, this method should return true. Otherwise, it should return false.
- A `lessThan` method that accepts another `Spacecraft` object as an argument. If the calling object's payload capacity is less than the argument's payload capacity, this method should return true. Otherwise, it should return false.

## Provided Code

In the `SpacecraftComparison` method, you have been provided with three instances of `Spacecraft` with different spacecraft names and payload capacities. Assume that this class is complete and correct.

There is also some code that demonstrates the use of each method as follows:

- Set the payload capacities of the spacecraft using the setter method.
- Compare two spacecraft objects using the `equals` method and print the result.
- Compare two spacecraft objects using the `greaterThan` method and print the result.
- Compare two spacecraft objects using the `lessThan` method and print the result.

Example Output:

```java
Are Spacecraft 1 and Spacecraft 2 equal? false
Is Spacecraft 2 greater than Spacecraft 3? true
Is Spacecraft 3 less than Spacecraft 1? true
```

Note: For the sake of this prompt, you can assume that the payload capacity is a positive real number and the spacecraft names are unique. The purpose of this challenge is to demonstrate object comparison based on their attributes.

</details>

<details>
  <summary>8-4 Spacecraft Management</summary>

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

</details>

<details>
  <summary>9-1 Press Release Fixer</summary>

# 9-1 Press Release Fixer

Remember when we spent all that time making sure that we were recruiting the highest quality astronauts with multiple choice tests, and fitness tests, and g-force tests? Remember when we also spent a bunch of time doing engineering calculations, inventorying spacecraft, and launching missions?

Turns out, there's more to running a space agency than just the space parts. We've been running a lot of missions lately and as a result, have been getting some attention from the news. We have an intern named Jerry that we assigned to media relations. They can spell, and their punctuation is pretty good, but they're from the texting generation, so for whatever reason, capital letters just aren't a thing for them.

We need you to write a program that takes what they write as a string and returns a copy of that string, but with appropriate capitalization. It's pretty straight forward. The first letter in the first sentence should always be capitalized, then the first letter of each new sentence should also be capitalized.

We're going to integrate this into some other code we have running on their computer, so you need to do it as a method named `sentenceCap` within the `PressRelease` class.

So in short, create a method that does the following:
Bad String in -> Fix the capitalization -> Return good String.

We've left a little bit of code in the main method for you to test with.

Assume that you only need to check for periods, not exclamation or question marks. Jerry can't capitalize correctly, you think he's going to know to use other punctuation?

</details>

<details>
  <summary>9-2 Password Verifier</summary>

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

</details>

<details>
  <summary>9-3 Space Number Cruncher</summary>

# 9-3 Space Number Cruncher

Our data sets have been getting bigger lately and calculating some of these things in our head has become cumbersome. We need some help to process and analyze some data encoded as strings. Your task is to write a program that takes a string of numeric data representing different measurements from a space probe and performs calculations on them.

Complete the `SpaceNumberCruncher` class to do the following:

- Create a method `calculateStatistics` that takes a string of numeric data as input. The string will contain numeric values separated by commas, representing measurements from the space probe.
- Create a method named `convertToDoubleArray` that takes the comma separated values, separates them at the commas, and returns them in a single double array.
- Create a method `calculateAverage` that takes all of the numbers in the double array created in `convertToDoubleArray`, and returns the average of those numbers.
- Create a method `findHighest` that returns the value of the highest number within the array.
- Create a method `findLowest` that returns the value of the lowest number within the array.

In addition, implement the main method that does the following:
Prompt the user to enter the space probe's data as a comma-separated string of numeric values.
Call the `calculateStatistics` method to compute the required statistics.
Display the average, highest, and lowest values with appropriate messages.

Sample input: `"123.5, 456.2, 789.9, 234.0, 567.8"`
Sample output:

```java
Space Probe Data Statistics:
Average measurement: 434.28
Highest measurement: 789.9
Lowest measurement: 123.5
```

Requirements:
Handle floating-point numeric values (e.g., decimal measurements).
Use a method for calculating statistics, as mentioned above.
Handle invalid input gracefully, such as non-numeric values or improperly formatted input.
Ensure your program handles both integer and floating-point values correctly.
Make sure to gracefully exit the program at the end.

Hint:
You can use the Double.parseDouble() method to convert the numeric strings to double values for calculations.

{Submit|assessment}(test-3455788452)

</details>

<details>
  <summary>9-4 Spacecraft Crew Assignment</summary>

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

</details>

<details>
  <summary>10-1 Crew Hierarchy</summary>

# 10-1 Crew Hierarchy

We're getting to the point where we have enough crews that it is getting tough to keep track of who is responsible for what. We need you to help us model some of the hierarchy in our astronaut teams.

Design a set of classes to model this hierarchical structure and demonstrate the interactions between different crew members. Your classes should include:

- `Astronaut`: The base class representing a generic crew member. Astronauts are responsible for completing general training and participating in space missions. They can perform basic tasks during the mission.
- `Commander`: A specialized class that inherits from Astronaut. Commanders are senior astronauts who lead space missions. They have additional training requirements, can make critical decisions during missions, and oversee the crew's activities.
- `Pilot`: Another specialized class that inherits from Astronaut. Pilots are skilled in spacecraft navigation and maneuvering. They undergo rigorous training for piloting the spacecraft, and they assist the Commander in executing mission tasks.

The `CrewHierarchy` class has been provided to test interactions between these crew members, demonstrating that Astronauts, Commanders, and Pilots each have their own set of responsibilities, training requirements, and actions they can take during missions.

Consider how you can represent the hierarchy, training, and actions in your classes, as well as how the different crew members collaborate and communicate during missions. While technically possible to solve this without inheritance, the goal of this exercise is to get you used to using inheritance. Tests will be looking to make sure that you have a hierarchy in place.

{Submit|assessment}(test-3455788452)

</details>

<details>
  <summary>10-2 Modular Employee Management</summary>

# 10-2 Modular Employee Management

We've got so many employees at this point that we need to start modularizing our employee management software. The important thing for this challenge is remembering that you may need to add to it later and will want to do minimal changes when that time comes.

## Step 1

Complete the `Employee` class.
This class should have the following attributes:

- A String for an employee's name.
- A String for an employee's ID number.
- A double for an employee's salary.

It should also have the following methods:

- A no-arg constructor that sets name to "", ID to "" and salary to 0.0.
- An overload constructor that accepts and assigns name, ID, and salary.
- A setter and getter for name.
- A setter and getter for ID number.
- A setter and getter for salary.

## Step 2

Complete the `Astronaut` class.
This class should extend the Employee class and have the following attributes:

- A String for mission name.
- A String for mission role.

It should also have the following methods:

- A no-arg constructor that sets the mission name to "" and mission role to "" while also invoking super to create an associated employee object.
- An overload constructor that accepts and assigns name, ID, salary, mission name, and mission role while also invoking super with name, ID, and salary as arguments.
- A setter and getter for mission name.
- A setter and getter for mission role.

## Step 3

Complete the `EmployeeManager` class to create a new astronaut using the prompts provided in that file.

**Hint:** Remember, this needs to be modular. You will be asked to expand upon it later. Use inheritance to solve this challenge.

{Submit|assessment}(test-3455788452)

</details>

<details>
  <summary>10-3 Extended Employee Manager</summary>

# 10.3 Extended Employee Manager

We need to expand that program you made in the last challenge. Astronaut and Employee weren't enough. We need another couple classes, one for commanders, which are astronauts with additional responsibilities and another for mission control staff. This challenge has the most tests of any challenge so far, but about half of them are just copies from the last challenge. If you have not done that challenge yet, you should do it first. However, if you do it right, you could do this one first, and then copy your code backwards to that challenge.

## Step 1

Copy your code from your completed `Astronaut` and `Employee` classes from the last challenge into the `Astronaut` and `Employee` classes in this challenge.

## Step 2

Complete the `Commander` class.
This class should have the following attributes:

- A String for `commandSpecialty`

It should also have the following methods:

- A no-arg constructor that sets the command specialty to "" while also invoking super to create associated `Astronaut` and `Employee` objects.
- An overload constructor that accepts and assigns name, ID, salary, mission name, mission role, and command specialty while also invoking super with name, ID, salary, mission name, and mission role as arguments.
- A setter and getter for command specialty.

## Step 3

Complete the `MissionControlStaff` class.
This class should extend the Employee class and have the following attributes:

- A String for role.

It should also have the following methods:

- A no-arg constructor that sets the role to "" while also invoking super to create an associated employee object.
- An overload constructor that accepts and assigns name, ID, salary, and role while also invoking super with name, ID, and salary as arguments..
- A setter and getter for role.

## Step 4

Complete the `EmployeeManager` class to create a new commander and a mission control staff member using the prompts provided in that file.

**Hint:** Remember, this needs to be modular.

{Submit|assessment}(test-3455788452)

</details>

<details>
  <summary>10-4 Spacecraft Manager</summary>

# 10-4 Spacecraft Manager

We're working on a series of space missions to explore different planets and moons. To manage the variety of spacecraft needed, we need your help creating an inheritance hierarchy for different types of spacecraft.

## Classes to create for this challenge

**Spacecraft (Base Class):**

- Create a `Spacecraft` class as the base class for all spacecraft.
- It should have fields for the spacecraft's `name`, `launchDate`, and `missionStatus`.
- Include methods for `setMissionStatus` and `getMissionStatus`.

**RoboticSpacecraft (Subclass):**

- Create a `RoboticSpacecraft` class that inherits from `Spacecraft`.
- Add fields specific to robotic spacecraft, such as the type of `instruments` it carries and its `powerSource`.
- Implement methods to control the robotic spacecraft's `operatingInstruments`.

**MannedSpacecraft (Subclass):**

- Create a `MannedSpacecraft` class that inherits from `Spacecraft`.
- Add fields specific to manned spacecraft, such as `numAstronauts`, `roleCount`, and `astronautRoles`.
- Implement methods to `assignAstronautRole` per astronaut and `performAstronautActivities`.

**OrbitalSpacecraft (Subclass):**

- Create an `OrbitalSpacecraft` class that inherits from `RoboticSpacecraft`.
- Add fields specific to orbital spacecraft, such as the `orbitType` and `altitude`.
- Implement methods to have the spacecraft `performOrbitalManuvers`.

**LanderSpacecraft (Subclass):**

- Create a `LanderSpacecraft` class that inherits from `RoboticSpacecraft`.
- Add fields specific to lander spacecraft, for the `landingGearType` and `scientificPayload`.
- Implement methods to `landOnSurface` and `conductScientificExperiments`.

**CrewedLanderSpacecraft (Subclass):**

- Create a `CrewedLanderSpacecraft` class that inherits from `LanderSpacecraft` and by extension `MannedSpacecraft`.
- Add a field specific to the crewed lander spacecraft for the `numAstronauts`.
- Combine the capabilities of a lander and a crewed spacecraft.
- Implement methods to manage the combined functions and interactions as well as `manageCrewedMission`.

## Instructions

- Design the inheritance hierarchy based on the provided classes. Guidance has been provided in the appropriate classes.
- Complete the unfinished classes to implement methods and behaviors specific to each spacecraft type while reusing common functionality from the base class.
- (OPTIONAL) Test your classes by creating instances of different spacecraft and executing their methods from `SpacecraftManager`
- By creating an inheritance chain with multiple layers, you'll effectively model the relationships between different types of spacecraft used in our space exploration missions. This challenge should help you practice designing complex inheritance structures and utilizing inheritance for code reusability.

{Submit|assessment}(test-3455788452)

</details>

<details>
  <summary>11-1 Ground Control Interaction</summary>

# 11-1 Ground Control Interaction

Alright, we have to admit, we've been having some problems lately. We've been using a string with two cups attached to communicate with our astronauts. Turns out that doesn't work anymore when in orbit and the spacecraft goes around the planet once every 90 minutes. We need a new way to communicate with our astronauts.

## Step 1

Complete the `Astronaut` class.
This class should have the following attributes:

- A `String` for `name`.
- A `StringBuilder` for `results`.

It should also have the following methods:

- A `getName` method that returns the `name`.
- A `getResults` method that returns the `results`.
- A `performTask` method that adds a `task` to the `results` `StringBuilder`.
  - This method should `throw` an `IllegalArgumentException` if a task to be added to the results is empty or add a new task to the list if not.

## Step 2

Complete the `GroundControl` class.
This class should ask for the astronaut's `name`, declare that the astronaut is ready for tasks, and then start a loop of adding tasks as the user enters them until the user enters "done". This loop should contain a `try catch` block where a valid task displays that the task has been added and an empty input displays the error message thrown from `Astronaut`. Finally, it should display the `results` of all of the tasks assigned to the astronaut.

We'll take your code and incorporate it into our own so that we can actually pass the task list up to our astronauts once complete.

</details>

<details>
  <summary>11-2 Ground Control Improved</summary>

# 11-2 Ground Control Improved

We found a major flaw in the last program you made. It's not your fault, but ground control got a little carried away and was trying to have astronauts do things that were not legal, are dangerous, or were physically impossible. You would think that a whole group of literal rocket scientists would be smart enough to understand that turning off life support systems is a bad idea, but here we are. We need you to make some modifications to your old code to prevent anyone from getting hurt.

## Step 1

Copy your `Astronaut` and `GroundControl` classes from the previous challenge to this one.

## Step 2

Complete the `InvalidTaskException` class. This class should have two constructors:

- A no-arg constructor to handle empty tasks that calls super to display: "Task cannot be empty."
- A constructor that accepts `task` as a parameter that calls super to display: "`task` is illegal, dangerous, or impossible."

## Step 3

Modify `Astronaut` and `GroundControl` to incorporate `InvalidTaskException`. These classes should work together to call the correct constructor from `InvalidTaskException` depending on whether or not a task has been entered or if the task is invalid. If the task is found to be invalid, you should invoke `InvalidTaskException`. There will be a check to make sure you are not using `Exception` directly, instead working through your new custom class.

Alright, we have to admit, we've been having some problems lately. We've been using a string with two cups attached to communicate with our astronauts. Turns out that doesn't work anymore when in orbit and the spacecraft goes around the planet once every 90 minutes. We need a new way to communicate with our astronauts.

Here is a list of invalid tasks. We do want to be able to expand this later, so we recommend an array:

> - Access other craft without authorization
> - Fire weapon
> - Turn off life support
> - Go for a jog
> - Go lie down in bed
> - Take a shower

</details>

<details>
  <summary>11-3 Secure Astronaut Information</summary>

# 11-3 Secure Astronaut Information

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

</details>

<details>
  <summary>Semester 1 End Project</summary>

# Semester 1 End Project

## Requirements

### 1) Main Menu

Your program must display a menu that repeats until the user quits.

**Menu must include at least:**

1. **Play Game**
2. **How To Play / Instructions**
3. **Quit**

The menu should reappear after finishing a game round.

---

### 2) One Playable Game

Choose **ONE** of the following game options (or propose your own with teacher approval):

#### Option A: Number Guessing

- Computer picks a random number (ex: 1–100)
- User guesses until correct
- Program says **too high / too low**
- Track number of guesses

#### Option B: Rock Paper Scissors

- User plays vs computer
- Best of 3 or Best of 5
- Track wins/losses/ties

#### Option C: Higher / Lower

- Show a random number
- User guesses if next number is higher or lower
- Track streak until wrong

---

### 3) Input Validation (Required)

Your program must not crash on bad input.

Examples:

- User types letters when a number is expected
- User enters menu choice outside valid range
- User presses enter without typing anything

Show an error message and ask again.

---

### 4) End-of-Game Summary

When a round ends, print a summary.

Examples:

- "You won in 7 guesses!"
- "Final score: Player 3 – Computer 2"
- "Longest streak: 6"

---

## Stretch Goals (Extra Credit / For Fast Finishers)

Pick any **two**:

- Difficulty selection (Easy/Medium/Hard changes range or rules)
- Scoreboard across rounds (store totals while program is running)
- Replay option at the end of the game (without returning to main menu)
- Add a second mini-game to the menu
- Add a "secret" option / easter egg
- Cleaner design: break logic into functions/methods (`showMenu()`, `playGame()`, etc.)

---

## Grading (50 Points)

### Core Requirements (30 pts)

- Menu works + loops correctly (10)
- Game is playable and follows rules (10)
- Input validation prevents crashes (5)
- End-of-game summary included (5)

### Code Quality (20 pts)

- Code is readable (names, spacing, organization) (10)
- Uses functions/methods or clean structure (10)

---

## Example Menu Output (Sample)

</details>

<details>
  <summary>Semester 1 End Project 2</summary>

# Semester 1 End Project 2

You will build a **Java console application** that simulates a simple point-of-sale (POS) system.  
Your program will display a store menu, allow the user to add/remove items from a cart, and print a receipt at checkout.

## Requirements (Must Have)

### 1) Store Items (Menu)

You must have **at least 6 store items**, each with:

- a **name**
- a **price**

You *should* use an `Item` class to hold item data. How you initialize the items is up to you.

---

### 2) Main Menu Loop

Your program must run in a loop until the user chooses to **Checkout** or **Exit**.

Your main menu must include these options:

1. View store items
2. Add item to cart
3. View cart
4. Remove item from cart
5. Checkout
6. Exit (no checkout)

---

### 3) Cart

Your cart must be stored using an `ArrayList`.

When a user adds an item, it must be stored in the cart and show up when viewing the cart.

---

### 4) View Cart + Subtotal

When the user chooses **View cart**, show:

- each item currently in the cart
- the **current subtotal**

---

### 5) Remove Item From Cart

Allow the user to remove an item by selecting its **cart index** (or cart number).

---

### 6) Checkout Receipt

When the user chooses **Checkout**, print a receipt that includes:

- all line items
- **subtotal**
- **tax**
- **total**

Use a constant tax rate, like:

```java
final double TAX_RATE = 0.06;
```

For exact grading specifications please see the rubric attached to the Canvas assignment.

</details>
