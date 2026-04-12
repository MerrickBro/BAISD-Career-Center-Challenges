// This file is complete and correct. Do not modify.
public class CrewHierarchy {
    public static void main(String[] args) {
        Astronaut astronaut = new Astronaut("Jeff Bezos"); // Space tourism is a thing now --- ha ha ha
        Commander commander = new Commander("Neil Armstrong");
        Pilot pilot = new Pilot("Buzz Aldrin");

        System.out.println("Astronaut " + astronaut.getName() + ":");

        System.out.println(astronaut.performBasicTask());

        System.out.println("\nCommander " + commander.getName() + ":");
        System.out.println(commander.performBasicTask());
        System.out.println(commander.makeCriticalDecision());
        System.out.println(commander.overseeCrewActivities());

        System.out.println("\nPilot " + pilot.getName() + ":");
        System.out.println(pilot.performBasicTask());
        System.out.println(pilot.navigateSpacecraft());
        System.out.println(pilot.assistCommander());
    }
}