public class MissionCloner {
    public static void main(String[] args) {
        // Create a SpaceMission object for the astroProbeMission
        SpaceMission astroProbeMission = new SpaceMission();
        astroProbeMission.constructor("Planet Explorer", "AstroProbe", true, true);

        // Create another SpaceMission object as a copy of the astroProbeMission
        SpaceMission cosmicVoyagerMission = new SpaceMission();
        cosmicVoyagerMission.copyConstructor(astroProbeMission);

        // Display the details of both space missions 
        System.out.println("AstroProbe Mission Details:");
        System.out.println("Mission Name: " + astroProbeMission.getMissionName()); // Complete this line
        System.out.println("Spacecraft Model: " + astroProbeMission.getCraftModel()); // Complete this line
        System.out.println("Advanced Sensor Array: " + astroProbeMission.getSensorArray()); // Complete this line
        System.out.println("Enhanced Communication System: " + astroProbeMission.getCommSystem()); // Complete this line

        System.out.println("\nCosmic Voyager Mission Details:");
        System.out.println("Mission Name: " + cosmicVoyagerMission.getMissionName()); // Complete this line
        System.out.println("Spacecraft Model: " + cosmicVoyagerMission.getCraftModel()); // Complete this line
        System.out.println("Advanced Sensor Array: " + cosmicVoyagerMission.getSensorArray()); // Complete this line
        System.out.println("Enhanced Communication System: " + cosmicVoyagerMission.getCommSystem()); // Complete this line
    }
}