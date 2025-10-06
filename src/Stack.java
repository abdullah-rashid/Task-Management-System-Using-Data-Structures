public class Stack {
    private Node top;
    private int counter;

    public Stack() {
        top = null;
        counter = 0;
    }

    public boolean isEmpty() {
        return (top == null);
    }

    public int stackSize() {
        return counter;
    }

    public void push(Task task) {
        Node newNode = new Node(task);
        newNode.next = this.top;
        this.top = newNode;
        this.counter++;
    }

    public Task pop() {
        if (this.isEmpty()) {
            System.out.println("Stack is Empty, pop cannot be executed");
            return null;
        } else {
            Task task = this.top.task;
            this.top = this.top.next;
            this.counter--;
            return task;
        }
    }

    public Task peek() {
        if (this.isEmpty()) {
            System.out.println("Stack is Empty, Peek cannot be executed");
            return null;
        } else {
            return this.top.task;
        }
    }

    public void displayStack() {
        Node current = top;
        while (current != null) {
            System.out.println(current.task);
            current = current.next;
        }
    }

    public void displayUncompleted() {
        Node current = top;
        while (current != null) {
            if (!current.task.completed) {
                System.out.println(current.task);
            }
            current = current.next;
        }
    }
}
