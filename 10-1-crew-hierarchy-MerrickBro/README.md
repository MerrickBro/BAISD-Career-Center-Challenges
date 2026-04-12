We're getting to the point where we have enough crews that it is getting tough to keep track of who is responsible for what. We need you to help us model some of the hierarchy in our astronaut teams. 

Design a set of classes to model this hierarchical structure and demonstrate the interactions between different crew members. Your classes should include:

- `Astronaut`: The base class representing a generic crew member. Astronauts are responsible for completing general training and participating in space missions. They can perform basic tasks during the mission.
- `Commander`: A specialized class that inherits from Astronaut. Commanders are senior astronauts who lead space missions. They have additional training requirements, can make critical decisions during missions, and oversee the crew's activities.
- `Pilot`: Another specialized class that inherits from Astronaut. Pilots are skilled in spacecraft navigation and maneuvering. They undergo rigorous training for piloting the spacecraft, and they assist the Commander in executing mission tasks.

The `CrewHierarchy` class has been provided to test interactions between these crew members, demonstrating that Astronauts, Commanders, and Pilots each have their own set of responsibilities, training requirements, and actions they can take during missions.

Consider how you can represent the hierarchy, training, and actions in your classes, as well as how the different crew members collaborate and communicate during missions. While technically possible to solve this without inheritance, the goal of this exercise is to get you used to using inheritance. Tests will be looking to make sure that you have a hierarchy in place.

{Submit|assessment}(test-3455788452)


I'm so confused on what to put in each class..??