public class Queue {
    private Node front, rear;
    private int counter;

    public Queue() {
        front = null;
        rear = null;
        counter = 0;
    }

    public boolean isEmpty() {
        return (counter == 0);
    }

    public int size() {
        return counter;
    }

    public void enqueue(Task task) {
        Node newNode = new Node(task);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        counter++;
    }

    public Task dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return null;
        } else if (counter == 1) {
            Task task = front.task;
            front = null;
            rear = null;
            counter--;
            return task;
        } else {
            Task task = front.task;
            front = front.next;
            counter--;
            return task;
        }
    }

    public void printQueue() {
        Node current = front;
        while (current != null) {
            System.out.println(current.task);
            current = current.next;
        }
    }

    public Node getFront() {
        return front;
    }
}
