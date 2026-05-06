package cousework;

import java.util.Scanner;
import java.util.InputMismatchException;

public class main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            try {
                System.out.println("\nTask Management System ");
                System.out.println("1. Add Task");
                System.out.println("2. View All Tasks");
                System.out.println("3. Search Task by ID");
                System.out.println("4. remove task by ID");
                System.out.println("5. Undo Last Task");
                System.out.println("6. Process highest priority Task");
                System.out.println("7. View History");
                System.out.println("8. View undo stack");
                System.out.println("9. undo processed Tasks");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        try {
                            System.out.print("Enter Task ID: ");
                            int taskId = scanner.nextInt();
                            scanner.nextLine();
                            System.out.print("Enter Task Title: ");
                            String title = scanner.nextLine();

                            String priority = "";
                            while (true) {
                                System.out.print("Enter Task Priority (High, Medium, Low): ");
                                priority = scanner.nextLine();
                                if (priority.equalsIgnoreCase("High") || priority.equalsIgnoreCase("Medium") || priority.equalsIgnoreCase("Low")) {
                                    break; // Valid priority, exit loop
                                } else {
                                    System.out.println("Error: Invalid priority. Please enter High, Medium, or Low.");
                                }
                            }

                            System.out.print("Enter Task completed (true/false): ");
                            String completeInput = scanner.next();
                            boolean complete = Boolean.parseBoolean(completeInput);

                            manager.addTask(taskId, title, priority, complete);
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Invalid input for ID or completed status. Please enter an integer or boolean.");
                            scanner.nextLine();
                        }

                        break;
                    case 2:
                        manager.showAllTasks();
                        break;
                    case 3:
                        System.out.print("Enter Task ID to search: ");
                        int searchId = scanner.nextInt();
                        scanner.nextLine();
                        manager.searchTask(searchId);
                        break;
                    case 4:
                        System.out.print("Enter Task ID to remove: ");
                        int removeId = scanner.nextInt();
                        scanner.nextLine();
                        manager.removeTask(removeId);
                        break;
                    case 5:
                        manager.undoLastTaskOperation();
                        break;
                    case 6:
                        manager.processTask();
                        break;
                    case 7:
                        manager.displayHistory();
                        break;
                    case 8:
                        manager.getTaskQueue().displayundoStack();
                        break;
                    case 9:
                        manager.undoProcessedTask();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input. Please enter an integer.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
}