@SuppressWarnings("FieldMayBeFinal")

public class Astronaut {
    // Attributes
    private String name;
    private String results;

    /* The Astronaut constructor accepts name,
       assigns the local name to the attribute 
       name, and creates a new results object. */
    public Astronaut(String name) {
        this.name = name;
        this.results = "";
    }

    /* The getName method accepts no arguments
       and returns the name as a String. */
    public String getName() {
        return name;
    }

    /* The isValid method accepts task. It has two String
       arrays to check for illegalTasks and impossibleTasks. If 
       is a task is illegal, dangerous or impossible, this method
       should return false. Otherwise, it should return true. */
    public boolean isValid(String task) {
        // Invalid tasks: "Access other craft without authorization"☻
        String[] illegalTasks = {"Access other craft without authorization", "Fire weapon", "Turn off life support", "Go for a jog", "Go lie down in bed", "Take a shower"};
        // "Fire weapon" // "Turn off life support" // "Go for a jog" // "Go lie down in bed" // "Take a shower"
        for (String illegalTask : illegalTasks) { // Usually I use int i = 0; but it recommended this.
            if (task.equalsIgnoreCase(illegalTask)) {
                return false;
            }
        }
        return true;
    }

    /* The performTask method accepts task, throws
       IllegalArgumentExceptions if the task is empty
       or adds the task to results if not */
    public void performTask(String task) {
        if (task.isEmpty()) {
            // For empty tasks: "Task cannot be empty."
            throw new IllegalArgumentException("Task cannot be empty.");
        } else if (!isValid(task)) {
            // Fo invalid tasks: "Invalid task requested."
            throw new IllegalArgumentException("Invalid task requested.");
        } else {
            // For valid tasks: "Task: [task]\n"
            results += "Task: " + task + "\n";
        }
    }

    /* The getResults method accepts no arguments
       and returns the results as a string. */
    public String getResults() {
        return results;
    }
}