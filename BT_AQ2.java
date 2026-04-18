/* Invert binary tree */
public class BT_AQ2 {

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

    public static Node Invert(Node root) {

        if (root == null) {
            return null;
        }
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;

        Invert(root.left);
        Invert(root.right);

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
             *    4  5 6  7
             * 
             * 
             * 
             *               1
                            / \
                           3   2
                          / \ / \
             *           7  6 5  4
             * 
             *            
             * 
             * 
             * 
             * 
             * 
             * 
             * 
             * 
         */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        preorder(root);
        Invert(root);
        System.out.println();
        preorder(root);
    }
}
