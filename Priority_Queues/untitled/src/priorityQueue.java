public class priorityQueue<T> {
    private Node<T> front;
    private Node<T> rear;

    public priorityQueue() {
        this.front = null;
        this.rear = null;
    }

    public void enqueue(T data, int priority){
        Node<T> newNode = new Node<>(data,priority);
        if (front == null){
            front = rear = newNode;
        } else if (front.getPriority() <= newNode.getPriority()){
            newNode.setNext(front);
            front = newNode;
        } else {
            Node<T> temp = front;
            while (temp.getNext() != null  &&  temp.getNext().getPriority() > newNode.getPriority()){
                temp = temp.getNext();
            }
            newNode.setNext(temp.getNext());
            temp.setNext(newNode);

            if (newNode.getNext() == null){
                rear = newNode;
            }
        }
    }

    public T dequeue(){
        if (front == null){
            System.out.println("Queue is empty");
        }

        T dequeudData = front.getData();
        front = front.getNext();
        return dequeudData;
    }

    public void print(){
        Node<T> temp = front;
        while (temp != null){
            System.out.println(temp.getData() + " ");
            temp = temp.getNext();
        }
    }
}
