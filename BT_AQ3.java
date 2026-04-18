/* delete all leaf nodes whose value will be given as n */

public class BT_AQ3 {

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

    public static Node DeleteLeaf(Node root, int n) {
        if (root == null) {
            return null;
        }

        root.left = DeleteLeaf(root.left, n);
        root.right = DeleteLeaf(root.right, n);

        if (root.left == null && root.right == null && root.data == n) {
            return null;
        }

        return root;
    }

    public static void preorder(Node root) {
        if (root == null) {
            //System.out.print("-1 ");
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        /* 
             * 
             *        1
             *       / \
             *      2   3 
             *     / \ / \ 
             *    7  7 6  7
             * 
             * 
             * 
             * /* */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(7);
        root.left.right = new Node(7);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        preorder(root);
        DeleteLeaf(root, 7);
        System.out.println();
        preorder(root);
    }
}
