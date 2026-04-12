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
