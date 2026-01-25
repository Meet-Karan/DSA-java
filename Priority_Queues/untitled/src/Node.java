public class Node<T> {
    private T data;
    private Node<T> next;
    private int priority;

    public Node(T data,  int priority) {
        this.data = data;
        this.next = null;
        this.priority = priority;
    }

    public T getData() {
        return data;
    }

    public Node<T> getNext() {
        return next;
    }

    public int getPriority() {
        return priority;
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }
}
