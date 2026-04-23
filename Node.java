public class Node {
    // The task stored in this node
    Task task;

    // Reference to the next node in the list (null if none)
    Node next;

    // Constructor: creates a node that holds a task
    public Node(Task task) {
        this.task = task;
        this.next = null; // initially no link to another node
    }
}