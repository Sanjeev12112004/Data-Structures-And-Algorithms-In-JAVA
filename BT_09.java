/* Binary Tree Part 2
 * 
 * Diameter of a tree (Approach 1)    --T.C.O(n2) time complexity is too much thats why we follow approach 2
 */

public class BT_09 {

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

    public static int height(Node root) {
        if (root == null) {
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);
        return Math.max(lh, rh) + 1;
    }

    public static int Diameter(Node root) {
        if (root == null) {
            return 0;
        }

        int ld = Diameter(root.left);
        int lh = height(root.left);
        int rd = Diameter(root.right);
        int rh = height(root.right);

        int self_d = (lh + rh + 1);

        return Math.max(self_d, Math.max(ld, rd));
    }

    public static void main(String[] args) {

        /*
         * 
         *        1
         *       / \
         *      2   3 
         *     / \ / \ 
         *    4  5 6  7
         */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        System.out.println(Diameter(root));

    }

}
