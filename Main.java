import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Task> allTasks = new ArrayList<>();
        Queue<Task> taskQueue = new LinkedList<>();
        Stack<Task> undoStack = new Stack<>();

        Scanner scanner = new Scanner(System.in);
        int idCounter = 1;

        while (true) {
            System.out.println("\n--- Task Scheduler Menu ---");
            System.out.println("1. Add new task");
            System.out.println("2. View next task in queue");
            System.out.println("3. Process next task");
            System.out.println("4. Undo last task");
            System.out.println("5. List all tasks");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            // Guard against non-numeric choices
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number (0-5).");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1: { // Add new task
                    System.out.print("Enter task name: ");
                    String name = scanner.nextLine().trim();

                    System.out.print("Enter priority (1-10): ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Priority must be a number. Task not added.");
                        scanner.nextLine();
                        break;
                    }
                    int priority = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    Task newTask = new Task(idCounter++, name, priority);
                    allTasks.add(newTask);
                    taskQueue.add(newTask);
                    undoStack.push(newTask);

                    System.out.println("Task added: " + newTask);
                    break;
                }

                case 2: { // View next task
                    Task next = taskQueue.peek();
                    System.out.println(next != null ? "Next task: " + next : "No pending tasks.");
                    break;
                }

                case 3: { // Process next task
                    Task processed = taskQueue.poll();
                    System.out.println(processed != null ? "Processed: " + processed : "No tasks to process.");
                    break;
                }

                case 4: { // Undo last task
                    if (undoStack.isEmpty()) {
                        System.out.println("No tasks to undo.");
                        break;
                    }
                    Task undone = undoStack.pop();
                    allTasks.remove(undone);
                    taskQueue.remove(undone);
                    System.out.println("Undid: " + undone);
                    break;
                }

                case 5: { // List all tasks via Iterator
                    if (allTasks.isEmpty()) {
                        System.out.println("No tasks available.");
                        break;
                    }
                    System.out.println("All tasks:");
                    Iterator<Task> it = allTasks.iterator();
                    while (it.hasNext()) {
                        System.out.println(it.next());
                    }
                    break;
                }

                case 0:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice! Enter a number 0-5.");
            }
        }
    }
}
