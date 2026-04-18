/* create mirror image of given BST   time complexity=O(n) */

public class BST_07 {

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

    public static Node Mirror(Node root) {
        if (root == null) {
            return null;
        }

        Node leftmirror = Mirror(root.left);
        Node rightmirror = Mirror(root.right);

        root.left = rightmirror;
        root.right = leftmirror;

        return root;
    }

    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        Node root = new Node(8);
        root.left = new Node(5);
        root.right = new Node(10);
        root.left.left = new Node(3);
        root.left.right = new Node(6);
        root.right.right = new Node(11);

        /* 
         * 
         * 
         * 
         *        8
         *       / \ 
         *      5   10
         *     / \    \
         *    3   6    11 
         * 
         * 
         * 
         * 
         * (mirror BST)
         *        8
         *       / \ 
         *      10  5 
         *     /   / \
         *    11  6   3 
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
         * 
         */
        root = Mirror(root);
        preorder(root);
    }

}
