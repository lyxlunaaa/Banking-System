// Stack class that extends LinkedList
// Implements LIFO (Last In, First Out) behavior
public class Stack extends LinkedList {

    // Push a task onto the stack (add to the front of the list)
    public void push(Task task) {
        addFirst(task);
    }

    // Pop a task from the stack (remove from the front of the list)
    public Task pop() {
        if (isEmpty()) {
            System.out.println("Error: Stack is empty.");
            return null;
        }
        // removeFirst() is inherited from LinkedList and returns a Node
        return removeFirst().task;
    }

    // Peek at the top of the stack without removing it
    public Task peek() {
        if (isEmpty()) {
            System.out.println("Error: Stack is empty.");
            return null;
        }
        return head.task; // head always points to the "top" of the stack
    }

    // Display all tasks in the stack
    @Override
    public void display() {
        System.out.println("Stack tasks:");
        super.display(); // use LinkedList's display method
    }
}