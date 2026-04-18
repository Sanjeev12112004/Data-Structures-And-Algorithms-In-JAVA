/* Count the number of nodes in a binary treee */

public class BT_07 {

    static class Node {

        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;

        }
    }

    public static int Count(Node root) {
        if (root == null) {
            return 0;
        }

        int l_count = Count(root.left);
        int r_count = Count(root.right);

        return (l_count + r_count + 1);
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);

        System.out.println(Count(root));
    }
}
