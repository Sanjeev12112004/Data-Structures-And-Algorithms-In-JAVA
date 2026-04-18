/* validate BST  */

public class BST_06 {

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

    public static Node insert(Node root, int val) {
        if (root == null) {
            root = new Node(val);
            return root;
        }
        if (root.data > val) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }

        return root;
    }

    public static boolean isValid_BST(Node root, Node min, Node max) {
        if (root == null) {
            return true;
        }
        if (min != null && root.data <= min.data) {
            return false;
        } else if (max != null && root.data >= max.data) {
            return false;
        }

        return isValid_BST(root.left, min, root) && isValid_BST(root.right, root, max);
    }

    public static void main(String[] args) {
        int values[] = {1, 1, 1};

        Node root = null;
        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);
        }

        if (isValid_BST(root, null, null)) {
            System.out.println("Valid");

        } else {
            System.out.println("Not valid");
        }
    }
}
