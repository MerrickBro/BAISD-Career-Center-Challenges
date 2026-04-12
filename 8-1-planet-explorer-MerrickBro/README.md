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
