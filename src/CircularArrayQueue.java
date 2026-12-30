public class CircularArrayQueue<E> {

    private E[] data;
    private int front;
    private int size;
    private int capacity;

    public CircularArrayQueue(int capacity) {
        this.capacity = capacity;
        data = (E[]) new Object[capacity];
        front = 0;
        size = 0;
    }

    public void enqueue(E item) {

        if (size == capacity) {
            System.out.println("Queue is full!");
            return;
        }

        int rear = (front + size) % capacity;

        data[rear] = item;
        size++;
    }

    public E dequeue() {

        if (size == 0) {
            System.out.println("Queue is empty!");
            return null;
        }

        E removed = data[front];

        data[front] = null;
        front = (front + 1) % capacity;
        size--;

        return removed;
    }

    public int size() {
        return size;
    }

    public void printQueue() {

        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(data[index] + " ");
        }

        System.out.println();
    }
}