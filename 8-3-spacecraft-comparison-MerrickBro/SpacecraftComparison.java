// This code is provided. Assume that it is correct. Feel free to change the values of the spacecraft to test your code.
public class SpacecraftComparison {
    public static void main(String[] args) {
        Spacecraft spacecraft1 = new Spacecraft("Starship A", 50000);
        Spacecraft spacecraft2 = new Spacecraft("Explorer 5", 72000);
        Spacecraft spacecraft3 = new Spacecraft("Voyager X", 50000);

        System.out.println(spacecraft1);
        System.out.println(spacecraft2);
        System.out.println(spacecraft3);

        System.out.println("Are " + spacecraft1.getSpacecraftName() + " and " +
                spacecraft2.getSpacecraftName() + " equal? " + spacecraft1.equals(spacecraft2));

        System.out.println("Is " + spacecraft2.getSpacecraftName() + " greater than " +
                spacecraft3.getSpacecraftName() + "? " + spacecraft2.greaterThan(spacecraft3));

        System.out.println("Is " + spacecraft3.getSpacecraftName() + " less than " +
                spacecraft1.getSpacecraftName() + "? " + spacecraft3.lessThan(spacecraft1));
    }
}
