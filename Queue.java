// Queue class that extends LinkedList
// Implements a priority queue where lower priority number = higher importance
public class Queue extends LinkedList {

    // Add a new task into the queue (sorted by priority)
    public void enqueue(Task task) {
        if (isEmpty()) {
            // If queue is empty, just add to the front
            addFirst(task);
            return;
        }

        // Create a new node for the task
        Node newNode = new Node(task);

        // Case 1: Task has higher priority (smaller number) than the head
        if (task.priority < head.task.priority) {
            newNode.next = head;
            head = newNode;
            return;
        }

        // Case 2: Traverse the list to find the correct spot
        // Keep moving while next task has equal or higher priority number
        Node current = head;
        while (current.next != null && current.next.task.priority <= task.priority) {
            current = current.next;
        }

        // Insert the new node at the correct position
        newNode.next = current.next;
        current.next = newNode;
    }

    // Remove and return the highest-priority task
    public Task dequeue() {
        if (isEmpty()) {
            System.out.println("Error: Queue is empty.");
            return null;
        }
        // removeFirst() comes from LinkedList and returns a Node, so we access .task
        return removeFirst().task;
    }

    // Display all tasks in the queue
    @Override
    public void display() {
        System.out.println("Queue tasks:");
        super.display(); // call LinkedList's display method
    }
}
