/* Minimum distance between two given nodes
 * 
 * 
 * T.C.=O(n)
 */

public class BT_16 {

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

    public static int Distance(Node root, int n) {
        if (root == null) {
            return -1;
        }
        if (root.data == n) {
            return 0;
        }

        int leftdist = Distance(root.left, n);
        int rightdist = Distance(root.right, n);

        if (leftdist == -1 && rightdist == -1) {
            return -1;
        }
        if (leftdist == -1) {
            return rightdist + 1;
        } else {
            return leftdist + 1;
        }
    }

    public static int MinDist(Node root, int n1, int n2) {
        Node lca = LCA(root, n1, n2);
        int dist1 = Distance(lca, n1);
        int dist2 = Distance(lca, n2);

        return (dist1 + dist2);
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
        int n1 = 4, n2 = 6;
        System.out.println(MinDist(root, n1, n2));
    }

}
