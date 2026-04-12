# 9-1 Press Release Fixer

Remember when we spent all that time making sure that we were recruiting the highest quality astronauts with multiple choice tests, and fitness tests, and g-force tests? Remember when we also spent a bunch of time doing engineering calculations, inventorying spacecraft, and launching missions?

Turns out, there's more to running a space agency than just the space parts. We've been running a lot of missions lately and as a result, have been getting some attention from the news. We have an intern named Jerry that we assigned to media relations. They can spell, and their punctuation is pretty good, but they're from the texting generation, so for whatever reason, capital letters just aren't a thing for them.

We need you to write a program that takes what they write as a string and returns a copy of that string, but with appropriate capitalization. It's pretty straight forward. The first letter in the first sentence should always be capitalized, then the first letter of each new sentence should also be capitalized.

We're going to integrate this into some other code we have running on their computer, so you need to do it as a method named `sentenceCap` within the `PressRelease` class.

So in short, create a method that does the following:
Bad String in -> Fix the capitalization -> Return good String.

We've left a little bit of code in the main method for you to test with.

Assume that you only need to check for periods, not exclamation or question marks. Jerry can't capitalize correctly, you think he's going to know to use other punctuation?
