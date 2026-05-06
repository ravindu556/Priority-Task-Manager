package cousework;

 public class CustomStack {
    private Node top;

    public CustomStack() {
        this.top = null;
    }

    public void push(Task data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    public Task pop() {
        if (isEmpty()) {
            return null;
        }
        Task data = top.data;
        top = top.next;
        return data;
    }

    public Task peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        int count = 0;
        Node current = top;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        Node current = top;
        System.out.print("Stack: ");
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}