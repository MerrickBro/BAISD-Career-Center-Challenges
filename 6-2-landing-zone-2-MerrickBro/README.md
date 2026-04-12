# Landing Zone Builder Application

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