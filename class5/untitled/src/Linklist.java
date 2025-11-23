public class Linklist<T> {
    private  Node<T> head;
    public void InsertAtBegning(T data){
        if(head == null){
            head = new Node(data);
            return;
        }
        Node<T> node = new Node<>(data);
        node.setNext(head);
        head=node;
    }

    public void InsertAtEnd(T data){
        if(head == null){
            head = new Node<>(data);
            return;
        }
        Node<T> temp =head;
        while (temp.getNext() != null){
            temp = temp.getNext();
        }
        temp.setNext(new Node<>(data));
    }
    public void deleteFirst(){
        if (head == null){
            System.out.println("List is empty");
            return;
        }
        head = head.getNext();
    }

    public void deleteLast(){
        if (head == null){
            System.out.println("List is empty");
            return;
        }
        Node<T> temp = head;
        while (temp.getNext()  !=null){
            temp = temp.getNext();
        }
        temp.setNext(null);
    }

    public void printList(){
        if (head == null){
            System.out.println("Node is empty");
            return;
        }
        Node<T> temp = head;
        while (temp != null){
            System.out.print(temp.getData()+" ");
            temp = temp.getNext();
        }

    }

    public Node<T> secondLastList(int k){
        if (head == null){
            System.out.println("Node is empty");
        }

         Node<T> fast  = head;
        Node<T> slow = head;
        for (int i = 0; i<k; i++){
            fast = fast.getNext();
        }
        while (fast!= null){
            fast = fast.getNext();
            slow = slow.getNext();
        }
        System.out.println(slow.getData());
        return slow;
    }

    

}
