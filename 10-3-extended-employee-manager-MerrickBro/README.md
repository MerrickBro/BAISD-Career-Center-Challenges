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
