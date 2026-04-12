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
