/*  LCA
 * Approach 2
 * 
 * 
 * T.C.=O(n)
 * S.C.=O(1)
 */

public class BT_15 {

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

    public static Node LCA(Node root, int n1, int n2) {

        // base case
        if (root == null) {
            return null;
        }

        if (root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLCA = LCA(root.left, n1, n2);
        Node rightLCA = LCA(root.right, n1, n2);

        if (leftLCA == null) {
            return rightLCA;
        }
        if (rightLCA == null) {
            return leftLCA;
        }

        return root;
    }

    public static void main(String[] args) {

        /* 
         *         1
         *        / \
         *       2   3 
         *      / \ / \
         *     4  5 6  7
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
        int n1 = 4, n2 = 2;
        System.out.println(LCA(root, n1, n2).data);
    }
}
