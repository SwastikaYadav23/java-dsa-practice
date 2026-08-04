package f_stackandqueue;
public class QueueUsingArray {
    int[] arr;
    int front;
    int rear;
    int size;
    public QueueUsingArray(int size) {
        this.size = size;
        arr = new int[size];
        front = -1;
        rear = -1;
    }
    public void enqueue(int value) {
        if (rear == size - 1) {
            System.out.println("Queue Overflow");
            return;
        }
        if (front == -1) {
            front = 0;
        }
        rear++;
        arr[rear] = value;
    }

    // Dequeue (Delete)
    public int dequeue() {

        if (front == -1 || front > rear) {
            System.out.println("Queue Underflow");
            return -1;
        }

        int removed = arr[front];
        front++;

        return removed;
    }

    // Peek (Front Element)
    public int peek() {

        if (front == -1 || front > rear) {
            System.out.println("Queue is Empty");
            return -1;
        }

        return arr[front];
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return front == -1 || front > rear;
    }

    // Check if queue is full
    public boolean isFull() {
        return rear == size - 1;
    }

    // Display Queue
    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.print("Queue: ");

        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        QueueUsingArray queue = new QueueUsingArray(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.display();

        System.out.println("Front Element: " + queue.peek());

        System.out.println("Removed: " + queue.dequeue());

        queue.display();

        queue.enqueue(40);
        queue.enqueue(50);

        queue.display();

        System.out.println("Is Empty: " + queue.isEmpty());
        System.out.println("Is Full: " + queue.isFull());
    }
}