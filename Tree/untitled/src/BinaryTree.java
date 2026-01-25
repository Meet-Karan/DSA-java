public class BinaryTree<T> {

    private BTNode<T> root;

    public BTNode<T> getRoot() {
        return root;
    }

    // Level-order insertion
    public void insert(T data) {
        BTNode<T> newNode = new BTNode<>(data);

        if (root == null) {
            root = newNode;
            return;
        }

        Queues<BTNode<T>> queue = new Queues<>();
        queue.enqueue(root);

        while (!queue.isEmpty()) {
            BTNode<T> node = queue.dequeue();

            if (node.getLeft() == null) {
                node.setLeft(newNode);
                return;
            } else {
                queue.enqueue(node.getLeft());
            }

            if (node.getRight() == null) {
                node.setRight(newNode);
                return;
            } else {
                queue.enqueue(node.getRight());
            }
        }
    }

    public void traversePreOrder() {
        traversePreOrder(root);
    }

    private void traversePreOrder(BTNode<T> node) {
        if (node == null) return;

        System.out.print(node.getData() + " ");
        traversePreOrder(node.getLeft());
        traversePreOrder(node.getRight());
    }

    public void traverseInOrder() {
        traverseInOrder(root);
    }

    private void traverseInOrder(BTNode<T> node) {
        if (node == null) return;

        traverseInOrder(node.getLeft());
        System.out.print(node.getData() + " ");
        traverseInOrder(node.getRight());
    }

    public void traversePostOrder() {
        traversePostOrder(root);
    }

    private void traversePostOrder(BTNode<T> node) {
        if (node == null) return;

        traversePostOrder(node.getLeft());
        traversePostOrder(node.getRight());
        System.out.print(node.getData() + " ");
    }



}
