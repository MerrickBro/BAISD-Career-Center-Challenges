# 10-4 Spacecraft Manager

We're working on a series of space missions to explore different planets and moons. To manage the variety of spacecraft needed, we need your help creating an inheritance hierarchy for different types of spacecraft.

## Classes to create for this challenge

**Spacecraft (Base Class):**

- Create a `Spacecraft` class as the base class for all spacecraft.
- It should have fields for the spacecraft's `name`, `launchDate`, and `missionStatus`.
- Include methods for `setMissionStatus` and `getMissionStatus`.

**RoboticSpacecraft (Subclass):**

- Create a `RoboticSpacecraft` class that inherits from `Spacecraft`.
- Add fields specific to robotic spacecraft, such as the type of `instruments` it carries and its `powerSource`.
- Implement methods to control the robotic spacecraft's `operatingInstruments`.

**MannedSpacecraft (Subclass):**

- Create a `MannedSpacecraft` class that inherits from `Spacecraft`.
- Add fields specific to manned spacecraft, such as `numAstronauts`, `roleCount`, and `astronautRoles`.
- Implement methods to `assignAstronautRole` per astronaut and `performAstronautActivities`.

**OrbitalSpacecraft (Subclass):**

- Create an `OrbitalSpacecraft` class that inherits from `RoboticSpacecraft`.
- Add fields specific to orbital spacecraft, such as the `orbitType` and `altitude`.
- Implement methods to have the spacecraft `performOrbitalManuvers`.

**LanderSpacecraft (Subclass):**

- Create a `LanderSpacecraft` class that inherits from `RoboticSpacecraft`.
- Add fields specific to lander spacecraft, for the `landingGearType` and `scientificPayload`.
- Implement methods to `landOnSurface` and `conductScientificExperiments`.

**CrewedLanderSpacecraft (Subclass):**

- Create a `CrewedLanderSpacecraft` class that inherits from `LanderSpacecraft` and by extension `MannedSpacecraft`.
- Add a field specific to the crewed lander spacecraft for the `numAstronauts`.
- Combine the capabilities of a lander and a crewed spacecraft.
- Implement methods to manage the combined functions and interactions as well as `manageCrewedMission`.

## Instructions

- Design the inheritance hierarchy based on the provided classes. Guidance has been provided in the appropriate classes.
- Complete the unfinished classes to implement methods and behaviors specific to each spacecraft type while reusing common functionality from the base class.
- (OPTIONAL) Test your classes by creating instances of different spacecraft and executing their methods from `SpacecraftManager`
- By creating an inheritance chain with multiple layers, you'll effectively model the relationships between different types of spacecraft used in our space exploration missions. This challenge should help you practice designing complex inheritance structures and utilizing inheritance for code reusability.

{Submit|assessment}(test-3455788452)
