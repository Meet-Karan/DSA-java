public class QueueList<T> {
    private Node<T> front;
    private Node<T> rear;
    private int size;

    public QueueList(int size) {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T data){
        Node<T> newNode =  new Node<>(data);
        if (front==null){
            front=rear= newNode;
            size++;
        }else {
            rear.setNext(newNode);
            rear = newNode;
            size++;
        }
    }

    public Node<T> dequeue(){
        if (front == null){
            System.out.println("Queue is empty");
            return null;
        }
        Node<T> temp = front;
        front= front.getNext();
        size--;
        return temp;
    }
}
