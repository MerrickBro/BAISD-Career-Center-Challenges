// This class is just for testing. You shouldn't need to change it.
// However, if you want to explore other interactions, this is the place.
public class SpacecraftManager {
  public static void main(String[] args) {

    // Set up the orbiter mission
    OrbitalSpacecraft orbiter = new OrbitalSpacecraft("Orbiter-1", "2023-08-09", "Spectrometer, Camera", "Solar Panels",
        "Low Earth", 300);
    orbiter.setMissionStatus("In Orbit");
    System.out.print("\nOrbital Spacecraft:\n" +
        orbiter.operateInstruments() + "\n" +
        orbiter.performOrbitalManeuvers() + "\n" +
        "Mission status: " + orbiter.getMissionStatus() + "\n\n");

    // Set up the crewed spacecraft mission
    MannedSpacecraft crewedSpacecraft = new MannedSpacecraft("Crewed-1", "2023-08-09", 3);
    crewedSpacecraft.setMissionStatus("In Progress");
    System.out.print("Crewed Spacecraft:\n" +
        crewedSpacecraft.assignAstronautRole("Commander") + "\n" +
        crewedSpacecraft.assignAstronautRole("Pilot") + "\n" +
        crewedSpacecraft.assignAstronautRole("Engineer") + "\n" +
        "Astronauts performing activities: " + crewedSpacecraft.performAstronautActivities() + "\n" +
        "Mission status: " + crewedSpacecraft.getMissionStatus() + "\n\n");

    // Set up the crewed lander mission
    CrewedLanderSpacecraft crewedLander = new CrewedLanderSpacecraft("Lander-1", "2023-08-09", "Spectrometer, Camera",
        "Solar Panels", "Retractable", "Geological Analysis", 2);
    crewedLander.setMissionStatus("Landed");
    System.out.print("Crewed Lander:\n" +
        orbiter.operateInstruments() + "\n" +
        crewedLander.landOnSurface() + "\n" +
        crewedLander.manageCrewedMission() + "\n" +
        "Mission status: " + crewedLander.getMissionStatus() + "\n");
  }
}
