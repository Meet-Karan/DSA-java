public class Queues<T> {

    private Node<T> front;
    private Node<T> rear ;


    public Queues() {
        front = null;
        rear = null;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);

        if (front == null) {
            front = rear = newNode;
        } else {
            rear.setNext(newNode);
            rear = newNode;
        }
    }

    public T dequeue() {
        if (front == null) {
            System.out.println("Queue is empty!");
            return null;
        }

        T value = front.getData();
        front = front.getNext();

        if (front == null) {
            rear = null;
        }

        return value;
    }

    public void display() {
        Node<T> temp = front;

        while (temp != null) {
            System.out.print(temp.getData() + " ");
            temp = temp.getNext();
        }

        System.out.println();
    }

    public boolean isEmpty() {
        return front == null;
    }
}