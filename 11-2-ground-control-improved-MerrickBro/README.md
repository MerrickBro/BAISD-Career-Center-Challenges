# Challenge 11.2 - Ground Control Improved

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
