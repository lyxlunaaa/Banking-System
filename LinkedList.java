public class LinkedList {
    // The head (first node) of the linked list
    protected Node head;

    // Constructor initializes the list as empty
    public LinkedList() {
        head = null;
    }

    // Checks if the list is empty
    public boolean isEmpty() {
        return head == null;
    }

    // Adds a new task at the beginning of the list
    public void addFirst(Task task) {
        Node newNode = new Node(task); // create new node
        newNode.next = head; // link new node to current head
        head = newNode; // update head to new node
    }

    // Adds a new task at the end of the list
    public void addLast(Task task) {
        Node newNode = new Node(task);
        if (isEmpty()) { // if list is empty, new node becomes head
            head = newNode;
            return;
        }
        Node temp = head;
        // traverse until reaching the last node
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode; // link last node to the new node
    }

    // Removes and returns the first node in the list
    public Node removeFirst() {
        if (isEmpty()) return null; // nothing to remove
        Node temp = head; // store the node to return
        head = head.next; // move head to the next node
        return temp; // return the removed node
    }

    // Displays all tasks in the list
    public void display() {
        if (isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        Node temp = head;
        // traverse and print each task
        while (temp != null) {
            System.out.println(temp.task); 
            temp = temp.next;
        }
    }
}