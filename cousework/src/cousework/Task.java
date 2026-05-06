package cousework;

public class Task {

        int Id;
        String title;
        String priority; // low, medium, high
        boolean completed;


        public Task(int id, String title, String priority,boolean completed) {
            this.Id = id;
            this.title = title;
            this.priority = priority;
            this.completed = completed;

        }
    public int getTaskId() {
        return Id;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        this.completed = true;
    }

    public void markIncomplete() {this.completed = false;}


        @Override
        public String toString() {
            return "[ID: " + Id + ", Title: " + title + ", Priority: " + priority + ", Completed: " + completed + "]";
        }

    public void displayTask() {
        System.out.println("Task ID: " + Id + " | Title: " + title + " | Priority: " + priority.toUpperCase() + " | Completed: " + completed);
    }
}





