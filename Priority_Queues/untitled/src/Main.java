public class Main {
    public static void main(String[] args) {

        priorityQueue<Integer> q = new priorityQueue<>();

        q.enqueue(10,2);
        q.enqueue(45, 3);
        q.enqueue(34,5);

        q.print();
        q.dequeue();
        q.enqueue(54,6);
        q.print();


    }
}