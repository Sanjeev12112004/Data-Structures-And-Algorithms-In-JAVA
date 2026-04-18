/* Q1
 * 
 * check binary tree is univalued or not
 * 
 * univalued-A **Univalued Binary Tree** is a binary tree in which **every node contains the same value**.

 */

public class BT_AQ1 {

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

    public static boolean check_Univalued(Node root, int n) {
        if (root == null) {
            return true;
        }

        if (root.data != n) {
            return false;
        }

        boolean leftnode = check_Univalued(root.left, n);
        boolean rightnode = check_Univalued(root.right, n);

        return (leftnode && rightnode);
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        // root.left = new Node(1);
        // root.right = new Node(1);
        // root.left.left = new Node(1);
        // root.left.right = new Node(1);
        // root.right.left = new Node(1);
        // root.right.right = new Node(1);

        boolean flag = check_Univalued(root, root.data);
        System.out.println(flag);
    }

}
