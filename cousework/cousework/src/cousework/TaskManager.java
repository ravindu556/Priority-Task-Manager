package cousework;

public class TaskManager {
    private TaskQueue taskQueue;
    private CustomStack historyStack; // Custom Stack for history

    public TaskManager() {
        this.taskQueue = new TaskQueue();
        this.historyStack = new CustomStack();
    }

    public void addTask(int taskId, String title, String priority, boolean complete) {
        Task newTask = new Task(taskId, title, priority, complete);
        taskQueue.enqueue(newTask);

        System.out.println("Task added: " + title + " (ID: " + newTask.getTaskId() + ")");
    }

    public void searchTask(int taskId) {
        Task foundTask = taskQueue.searchTaskById(taskId);
        if (foundTask != null) {
            System.out.println("Task Found:");
            foundTask.displayTask();
        } else {
            System.out.println("Task with ID " + taskId + " not found.");
        }
    }

    public void processTask() {
        Task completedTask = taskQueue.dequeue();
        if (completedTask != null) {
            completedTask.markCompleted();
            historyStack.push(completedTask); // Add to history
            System.out.println("Processing task: " + completedTask.getTitle());
        }
    }

    public void viewNextTask() {
        Task nextTask = taskQueue.peekQueue();
        if (nextTask != null) {
            System.out.println("Next Task in Queue:");
            nextTask.displayTask();
        }
    }

    public void showAllTasks() {
        taskQueue.displayQueue();
    }


    public void removeTask(int taskId) {
        boolean removed = taskQueue.removeTaskById(taskId);
        if (removed) {
            System.out.println("Task with ID " + taskId + " removed.");
        } else {
            System.out.println("Task with ID " + taskId + " not found.");
        }
    }

    public void undoLastTaskOperation() {
        Task undoneTask = taskQueue.undoLastOperation();
        if (undoneTask != null) {
            //   historyStack.push(undoneTask); // Add to history
            removeTaskFromHistory(undoneTask);
            System.out.println("Undo: Task " + undoneTask.getTitle() + " (ID: " + undoneTask.getTaskId() + ") re-added.");
        } else {
            System.out.println("Undo: No operations to undo.");
        }
    }

    public void undoProcessedTask() {
        Task undoneTask = taskQueue.undoProcessedTask();
        if (undoneTask != null) {
            undoneTask.markIncomplete();
            removeTaskFromHistory(undoneTask);
            System.out.println("Undo Processed Task: " + undoneTask.getTitle() + " (ID: " + undoneTask.getTaskId() + ") re-added.");
        } else {
            System.out.println("Undo Processed Task: No operations to undo.");
        }
    }
    private void removeTaskFromHistory(Task taskToRemove) {
        CustomStack tempStack = new CustomStack();
        CustomStack reverseTempStack = new CustomStack();
        boolean found = false;

        while (!historyStack.isEmpty()) {
            Task currentTask = (Task) historyStack.pop();
            if (currentTask.getTaskId() == taskToRemove.getTaskId()) {
                found = true;
            } else {
                tempStack.push(currentTask);
            }
        }


        while (!reverseTempStack.isEmpty()) {
            historyStack.push((Task) reverseTempStack.pop());
        }
    }

    public void displayHistory() {
        if (historyStack.isEmpty()) {
            System.out.println("Task History is empty.");
            return;
        }

        CustomStack tempStack = new CustomStack(); // Temporary stack
        System.out.println("=== Task History ===");

        while (!historyStack.isEmpty()) {
            Task task = (Task) historyStack.pop();
            task.displayTask(); // Assuming Task has a displayTask() method
            tempStack.push(task);
        }

        // Restore the historyStack
        while (!tempStack.isEmpty()) {
            historyStack.push((Task) tempStack.pop());
        }
    }

    public TaskQueue getTaskQueue() {
        return taskQueue;

    }



}





