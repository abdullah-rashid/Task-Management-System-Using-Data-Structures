import java.util.Scanner;

public class Main {
    private static Scanner scan = new Scanner(System.in);
    private static LinkedList tasks = new LinkedList();
    private static Queue completedTasksQueue = new Queue();
    private static Stack urgentTasksStack = new Stack();

    public static void main(String[] args) {
        int choice = 0;
        do {
            System.out.println("\nTask Management System");
            System.out.println("1. Add Task");
            System.out.println("2. Show All Tasks by Due Date");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Show Completed Tasks");
            System.out.println("5. Show Urgent Tasks");
            System.out.println("6. Show Tasks by Category");
            System.out.println("7. Exit");
            System.out.print("Enter option: ");
            choice = scan.nextInt();
            scan.nextLine();
            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    showAllTasks();
                    break;
                case 3:
                    markTaskAsCompleted();
                    break;
                case 4:
                    showCompletedTasks();
                    break;
                case 5:
                    showUrgentTasks();
                    break;
                case 6:
                    showTasksByCategory();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 7);
    }

    private static void addTask() {
        System.out.print("Enter the task name: ");
        String title = scan.nextLine();

        System.out.print("Enter category: ");
        String category = scan.nextLine();

        System.out.print("Enter day (1-31): ");
        int dueDay = scan.nextInt();

        System.out.print("Enter month (1-12): ");
        int dueMonth = scan.nextInt();

        System.out.print("Enter year: ");
        int dueYear = scan.nextInt();

        System.out.print("Select option (1 for Urgent, 2 for Normal): ");
        int urgencyOption = scan.nextInt();
        scan.nextLine();
        boolean urgent = (urgencyOption == 1);

        Task task = new Task(title, dueDay, dueMonth, dueYear, urgent, category);
        tasks.add(task);

        if (urgent) {
            urgentTasksStack.push(task);
        }

        System.out.println("Task added successfully.");
    }

    private static void showAllTasks() {
        System.out.println("All Tasks:");
        LinkedList allTasks = mergeTasks(tasks, completedTasksQueue);
        allTasks.display();
    }

    private static void markTaskAsCompleted() {
        System.out.println("Select a task to mark as completed:");
        for (int i = 0; i < tasks.getSize(); i++) {
            System.out.println((i + 1) + ". " + tasks.getTaskAt(i));
        }
        System.out.print("Enter the number of the task (starting from 1): ");
        int taskNumber = scan.nextInt();
        scan.nextLine();

        if (taskNumber > 0 && taskNumber <= tasks.getSize()) {
            Task task = tasks.getTaskAt(taskNumber - 1);
            task.completed = true;
            completedTasksQueue.enqueue(task);
            tasks.remove(task);
            System.out.println("Task marked as completed.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    private static void showCompletedTasks() {
        if (completedTasksQueue.isEmpty()) {
            System.out.println("No completed tasks.");
        } else {
            System.out.println("Completed Tasks:");
            completedTasksQueue.printQueue();
        }
    }

    private static void showUrgentTasks() {
        if (urgentTasksStack.isEmpty()) {
            System.out.println("No urgent tasks.");
        } else {
            System.out.println("Urgent Tasks:");
            urgentTasksStack.displayUncompleted();
        }
    }

    private static void showTasksByCategory() {
        System.out.println("Tasks by Category:");

        LinkedList categoryList = new LinkedList();
        Node current = tasks.getHead();
        while (current != null) {
            Task task = current.task;
            if (!categoryExists(categoryList, task.getCategory())) {
                categoryList.add(new Task(task.getCategory(), 0, 0, 0, false, "CategoryPlaceholder"));
            }
            current = current.next;
        }

        Node completedCurrent = completedTasksQueue.getFront();
        while (completedCurrent != null) {
            Task task = completedCurrent.task;
            if (!categoryExists(categoryList, task.getCategory())) {
                categoryList.add(new Task(task.getCategory(), 0, 0, 0, false, "CategoryPlaceholder"));
            }
            completedCurrent = completedCurrent.next;
        }

        Node categoryNode = categoryList.getHead();
        while (categoryNode != null) {
            String category = categoryNode.task.title;
            System.out.println("Category: " + category);
            current = tasks.getHead();
            while (current != null) {
                Task task = current.task;
                if (task.getCategory().equals(category)) {
                    System.out.println("  " + task);
                }
                current = current.next;
            }

            completedCurrent = completedTasksQueue.getFront();
            while (completedCurrent != null) {
                Task task = completedCurrent.task;
                if (task.getCategory().equals(category)) {
                    System.out.println("  " + task);
                }
                completedCurrent = completedCurrent.next;
            }

            categoryNode = categoryNode.next;
        }
    }

    private static boolean categoryExists(LinkedList categoryList, String category) {
        Node current = categoryList.getHead();
        while (current != null) {
            if (current.task.title.equals(category)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    private static LinkedList mergeTasks(LinkedList tasks, Queue completedTasksQueue) {
        LinkedList mergedList = new LinkedList();

        Node current = tasks.getHead();
        while (current != null) {
            mergedList.add(current.task);
            current = current.next;
        }

        Node completedCurrent = completedTasksQueue.getFront();
        while (completedCurrent != null) {
            mergedList.add(completedCurrent.task);
            completedCurrent = completedCurrent.next;
        }

        return mergedList;
    }
}
