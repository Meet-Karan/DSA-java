public class Main {
    static void main(String[] args) {
        BinaryTree<String> tree = new BinaryTree<>();
        tree.insert("A");
        tree.insert("B");
        tree.insert("C");
        tree.insert("D");
        tree.insert("E");
        tree.insert("F");
        tree.insert("G");
        tree.insert("H");
        tree.insert("I");

        System.out.println();

        System.out.println("Pre Order  Tree");
        tree.traversePreOrder();

        System.out.println();
        System.out.println("In Order Tree");
        tree.traverseInOrder();

        System.out.println();
        System.out.println("Post Order Tree");
        tree.traversePostOrder();
    }
}