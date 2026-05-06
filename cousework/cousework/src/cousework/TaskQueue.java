package cousework;



public class TaskQueue {
    private Node queueFront;
    private Node queueRear;
    private CustomStack undoStack; // Custom Stack for Undo
     private CustomStack processedundoStack;


    public TaskQueue() {
        queueFront = null;
        undoStack = new CustomStack();
        this.processedundoStack = new CustomStack();
    }


    public void enqueue(Task newTask) {
        Node newNode = new Node(newTask);

        if (queueFront == null) {
            queueFront = newNode;
            queueRear = newNode;
        } else {
            Node current = queueFront;
            Node previous = null;

            while (current != null && comparePriority(newTask.getPriority(), current.data.getPriority()) > 0) {
                previous = current;
                current = current.next;
            }

            if (previous == null) {
                newNode.next = queueFront;
                queueFront = newNode;
            } else {
                newNode.next = current;
                previous.next = newNode;
            }

            if (current == null) {
                queueRear = newNode;
            }
        }
    }
    public Task dequeue() {
        if (queueFront == null) {
            return null;
        }
        Task task = (Task) queueFront.data;
        queueFront = queueFront.next;
        processedundoStack.push(task);

        return task;
    }
    public Task undoProcessedTask() {
        if (processedundoStack.isEmpty()) {
            return null;
        }
        Task undoneTask = (Task) processedundoStack.pop();
        enqueue(undoneTask); // Re-add to queue
        return undoneTask;
    }
    public Task searchTaskById(int taskId) {
        Node current = queueFront;
        while (current != null) {
            if (((Task) current.data).getTaskId() == taskId) {
                return (Task) current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean removeTaskById(int taskId) {
        if (queueFront == null) {
            return false;
        }

        Node current = queueFront;
        Node previous = null;

        while (current != null) {
            if (((Task) current.data).getTaskId() == taskId) {
                if (previous == null) {
                    queueFront = current.next;
                } else {
                    previous.next = current.next;
                }
                undoStack.push((Task) current.data); // Add to undo stack before removal
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public Task peekQueue() {
        return queueFront != null ? (Task) queueFront.data : null;
    }

    public boolean isQueueEmpty() {
        return queueFront == null;
    }

    public void displayQueue() {
        if (queueFront == null) {
            System.out.println("No tasks in the queue.");
            return;
        }

        Node current = queueFront;
        System.out.println("=== Task Queue  ===");
        while (current != null) {
            ((Task) current.data).displayTask();
            System.out.println("--------------------");
            current = current.next;
        }
    }

    public Task undoLastOperation() {
        if (undoStack.isEmpty()) {
            return null;
        }
        Task undoneTask = (Task) undoStack.pop();
        enqueue(undoneTask);
        return undoneTask;
    }

    public void displayundoStack() {


        if (undoStack.isEmpty()) {
            System.out.println("Undo stack is empty.");
            return;
        }

        CustomStack tempStack = new CustomStack();
        System.out.println("=== Undo Tasks ===");

        while (!undoStack.isEmpty()) {
            Task task = (Task) undoStack.pop();
            task.displayTask();
            tempStack.push(task);
        }

        // Restore the deletedTasks stack
        while (!tempStack.isEmpty()) {
            undoStack.push((Task) tempStack.pop());
        }
    }
    private int comparePriority(String priority1, String priority2) {
        String p1 = priority1.toUpperCase();
        String p2 = priority2.toUpperCase();

        if (p1.equals(p2)) {
            return 0;
        } else if (p1.equals("LOW")) {
            return 1;
        } else if (p2.equals("LOW")) {
            return -1;
        } else if (p1.equals("MEDIUM")) {
            return 1;
        } else if (p2.equals("MEDIUM")) {
            return -1;
        } else if (p1.equals("HIGH")){
            return -1;
        } else if (p2.equals("HIGH")){
            return 1;
        } else {
            System.out.println("Error: Invalid priority entered. Defaulting to lowest priority.");
            return 1;
        }
    }
}