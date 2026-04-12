# 8-2 Moon Land

Crazy story, we won a contract with the UN to acquire some of the land on the moon. That's right, this problem has nothing to do with actually landing on the moon, we just get some of it. Problem is, some of the land on the moon is already claimed, and our claims have to total the same amount as the other contractors get meaning we have to do some calculations to find new pieces of land that we can claim for ourselves based on what has already been claimed.

![LandTractUML](LandTractUML.jpg)

## Step 1

Complete the `LandTract` class with two attributes, one for `length` and one for `width`. The class should also have an `equals` method, an `area` method, and a `toString` method. Use the `LandTractUML.jpg` file for more details about what this class should look like.

## Step 2

Complete the `LandCompare` class to demonstrate a program that asks the user to enter the dimensions for our proposed tract of land and the dimensions of a competitor's piece of land. Then use those dimensions to create and compare the two tracts of land. Finally, create an output using the methods from `LandTract` to display the area of each tract of land and then indicate whether the tracts are of equal size. When comparing two tracts of land, the area of the two tracts is what you should be comparing.
