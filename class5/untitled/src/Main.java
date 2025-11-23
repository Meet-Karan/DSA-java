
 public class Main{
     static void main(String[] args) {
         Linklist<Integer> intList = new Linklist<>();
         intList.InsertAtEnd(10);
         intList.InsertAtEnd(20);
         intList.InsertAtBegning(5);
         intList.InsertAtBegning(2);
         intList.InsertAtBegning(15);

         System.out.println("Integer List");
         intList.printList();
         System.out.println();
         intList.secondLastList(4);

     }
 }
