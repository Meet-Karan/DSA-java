public class Main {
    static void main(String[] args) {
        QueueList<Integer> Queue = new QueueList<>(4);
        Queue.enqueue(6);
        Queue.enqueue(2);
        Queue.enqueue(3);
        Queue.dequeue();
        System.out.println();
    }
}