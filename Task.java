// Task class represents a single task with name, description, priority, and status
public class Task {
    String name;        // Task name/title
    String description; // Task details
    int priority;       // Task priority (1 = highest, 5 = lowest)
    boolean completed;  // Whether the task is completed or not

    // Constructor to initialize a new task with given name, description, and priority
    public Task(String name, String description, int priority) {
        this.name = name;
        this.description = description;
        this.priority = priority;
        this.completed = false; // default: not completed
    }

    // Mark the task as completed
    public void markCompleted() {
        this.completed = true;
    }

    // String representation of the task, useful for printing
    @Override
    public String toString() {
        return "[Task: " + name +
               ", Desc: " + description +
               ", Priority: " + priority +
               ", Completed: " + completed + "]";
    }
}