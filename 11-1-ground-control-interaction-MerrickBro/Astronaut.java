@SuppressWarnings("FieldMayBeFinal")

class Astronaut {
    // Attributes
    private String name;
    private String results;

    /* The Astronaut constructor accepts name,
       assigns the local name to the attribute 
       name, and creates a new results object. */
    public Astronaut(String n) {
        this.name = n;
        this.results = "";
    }

    /* The getName method accepts no arguments
       and returns the name as a String. */
    public String getName() {
        return this.name;
    }

    /* The performTask method accepts task, throws
       IllegalArgumentExceptions if the task is empty
       or adds the task to results if not */
    public void performTask(String task) {
        if (task.trim().isEmpty()) {
            // For invalid tasks: "Task cannot be empty."
            throw new IllegalArgumentException("Task cannot be empty.");
        } else {
            // For valid tasks: "Task: [task]\n"
            this.results += "Task: " + task + "\n";
        }
    }

    /* The getResults method accepts no arguments
       and returns the results as a string. */
    public String getResults() {
        return this.results;
    }
}