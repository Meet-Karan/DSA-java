public class Stack<T> {
    private Node<T> top;
    private int limit;
    private int size;

    public Stack(int limit) {
        this.limit = limit;
        this.size = 0;
    }

    public void push(T data) throws Exception {
        if (top  == null){
            top = new Node<>(data);
            size++;
            return;
        }
        if(size<limit) {
            Node<T> newNode = new Node<>(data);
            newNode.setNext(top);
            top = newNode;
            size++;
        }else{
            throw new Exception("Stack Overflow");
        }
    }

    public Node pop() throws  Exception {
        Node temp = top;
        if (top != null){
        top = top.getNext();
        return temp;
        }
        throw new Exception("Stack Underflow");
    }

}
