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
