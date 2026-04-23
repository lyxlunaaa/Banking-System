import java.util.InputMismatchException;
import java.util.Scanner;

// TaskManager provides a console-based menu for managing tasks using Stack and Queue
public class TaskManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack stack = new Stack();  // Stack to manage tasks (LIFO)
        Queue queue = new Queue();  // Queue to manage tasks (priority-based FIFO)

        // Infinite loop for menu until user exits
        while (true) {
            // Menu options
            System.out.println("\nTask Manager Menu:");
            System.out.println("1. Push Task to Stack");
            System.out.println("2. Pop Task from Stack");
            System.out.println("3. Enqueue Task to Queue");
            System.out.println("4. Dequeue Task from Queue");
            System.out.println("5. Display Stack");
            System.out.println("6. Display Queue");
            System.out.println("7. Exit");

            int choice = -1;
            try {
                System.out.print("Enter choice: ");
                choice = sc.nextInt(); // Read menu option
                sc.nextLine(); // Consume newline character
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number from 1-7.");
                sc.nextLine(); // Clear invalid input
                continue;
            }

            switch (choice) {
                case 1: // Push task to stack
                    System.out.print("Enter task name: ");
                    String name1 = sc.nextLine();
                    System.out.print("Enter description: ");
                    String desc1 = sc.nextLine();
                    int prio1 = getPriority(sc); // Get priority safely
                    Task newStackTask = new Task(name1, desc1, prio1);
                    stack.push(newStackTask);
                    System.out.println("Task added!: " + newStackTask);
                    break;

                case 2: // Pop task from stack
                    Task popped = stack.pop();
                    if (popped != null) {
                        popped.markCompleted();
                        System.out.println(" Completed: " + popped);
                    }
                    break;

                case 3: // Enqueue task to queue
                    System.out.print("Enter task name: ");
                    String name2 = sc.nextLine();
                    System.out.print("Enter description: ");
                    String desc2 = sc.nextLine();
                    int prio2 = getPriority(sc);
                    Task newQueueTask = new Task(name2, desc2, prio2);
                    queue.enqueue(newQueueTask);
                    System.out.println("Task added! " + newQueueTask);
                    break;

                case 4: // Dequeue task from queue
                    Task dequeued = queue.dequeue();
                    if (dequeued != null) {
                        dequeued.markCompleted();
                        System.out.println("Completed: " + dequeued);
                    }
                    break;

                case 5: // Display stack contents
                    stack.display();
                    break;

                case 6: // Display queue contents
                    queue.display();
                    break;

                case 7: // Exit program
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Helper method to get valid task priority from user
    private static int getPriority(Scanner sc) {
        int priority = -1;
        while (priority < 1 || priority > 5) {
            try {
                System.out.print("Enter priority (1-5): ");
                priority = sc.nextInt();
                sc.nextLine(); // Consume newline
                if (priority < 1 || priority > 5) {
                    System.out.println("Priority must be between 1 and 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 5.");
                sc.nextLine(); // Clear invalid input
            }
        }
        return priority;
    }
}