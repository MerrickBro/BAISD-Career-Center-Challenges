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
