import java.util.Scanner;
@SuppressWarnings("ConvertToTryWithResources")

public class EngineTest {
    public static void main(String[] args) {
        // Create your variables.    
        double fuelRequired;
        double fuelPerSecond;
        double burnTime;
        
        // Create a scanner object for the keyboard.
        Scanner input = new Scanner(System.in);

        // Get the fuel per second used.
        System.out.println("How many kilograms of fuel does the engine use per second?");
        fuelPerSecond = input.nextDouble();

        // Get the length of the burn in seconds.
        System.out.println("How long will the engine be on?");
        burnTime = input.nextDouble();

        // Calculate the amount of fuel required.
        fuelRequired = fuelPerSecond * burnTime;

        // Display the fuel required.
        System.out.println("You need "+fuelRequired+" kilograms of fuel");

        // A little extra "practice"
        System.out.println("Alright, so what's your name?");
        String name = input.next();
        System.out.println("That's a very interesting name, " + name + ".");

        // Exit the program.
        input.close();
        System.exit(0);
    }
}

// Used some google to learn., writing this stuff here to help me understand. `import java.util.Scanner` grabs the scanner service so it may be used later.
// `Scanner input = new Scanner(System.in)` allows you to call `input.next` to put into a variable whether that be a string: `next()` or a double: `nextDouble()` etc..
// And then `System.out.println` is just like print()..
// `System.exit()` just ends the program.