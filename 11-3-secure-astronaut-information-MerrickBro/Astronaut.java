// Import java io and scanner
import java.io.*;
import java.util.Scanner;
@SuppressWarnings("FieldMayBeFinal")

// Create an Astronaut class that implements the Serializable class
public class Astronaut implements Serializable {
    // Create attributes for name, age, and specialty
    private String name;
    private int age;
    private String specialty;
    
    /* The constructor should accept name, age, and specialty and then 
    assign the local variable values to their corresponding attributes. */
    public Astronaut(String name, int age, String specialty) {
        this.name = name;
        this.age = age;
        this.specialty = specialty;
    }
    
    /* The createAstronaut method accepts a scanner object and
    return an Astronaut object based on answers to questions. */
    public static Astronaut createAstronaut(Scanner inp) {
        // Ask: "Enter the astronaut's name: " and get the input.
        System.out.print("Enter the astronaut's name: ");
        String name = inp.nextLine();
        // Ask: "Enter the astronaut's age: " and get the input.
        System.out.print("Enter the astronaut's age: ");
        int age = inp.nextInt();
        inp.nextLine();
        // Ask: "Enter the astronaut's specialty: " and get the input.
        System.out.print("Enter the astronaut's specialty: ");
        String specialty = inp.nextLine();
        
        return new Astronaut(name, age, specialty);
    }
    
    @SuppressWarnings("CallToPrintStackTrace")
    /* The saveToFile method accepts a filename and throws an IOException.
    It's responsible for saving the current Astronaut object to a .dat file with the specified filename.
    @param filename The name of the file (without the .dat extension) to which the Astronaut object will be saved.
    @throws IOException If an IO error occurs during the file writing process. */
    public void saveToFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename + ".dat"))) {
            // Use the writeObject method from the ObjectOutputStream object and pass through this object.
            oos.writeObject(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("CallToPrintStackTrace")
    /* The loadFromFile method accepts a filename and throws IOException and ClassNotFoundException.
       It's responsible for loading an Astronaut object from a .dat file with the specified filename.
       @param filename The name of the file (without the .dat extension) from which to load the Astronaut object.
       @return The loaded Astronaut object.
       @throws IOException If an IO error occurs during the file reading process.
       @throws ClassNotFoundException If the class of the object being loaded cannot be found. */
    public static Astronaut loadFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename + ".dat"))) {
            return (Astronaut) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    // The getAstronautInfo method returns the following string:
    public String getAstronautInfo() {
        // "Astronaut Information:\n" // "Name: [name]\n" // "Age: [age]\n" // "Specialty: [specialty]"
        return ("\nAstronaut Information: \nName: " + name + "\nAge: " + age + "\nSpecialty: " + specialty);
    }
}
