public class LinkedQueue<T> {

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
            next = null;
        }
    }

    private Node front;
    private Node rear;
    private int count;

    public void enqueue(T data) {
        Node newNode = new Node(data);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    public T dequeue() {
        if (front == null) {
            return null;
        }

        T data = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        count--;
        return data;
    }

    public T first() {
        if (front == null) {
            return null;
        }
        return front.data;
    }

    public int size() {
        return count;
    }

    public void printQueue() {
        Node current = front;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}