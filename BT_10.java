/* Diameter of tree approach 2 
 * 
 * here time complexity will be O(n),,,, best approach always consider this
 */

public class BT_10 {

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

    static class Info {

        int d;
        int ht;

        public Info(int d, int ht) {
            this.d = d;
            this.ht = ht;
        }
    }

    public static Info diameter(Node root) {
        if (root == null) {
            return new Info(0, 0);
        }

        Info leftInfo = diameter(root.left);
        Info rightInfo = diameter(root.right);

        int diam = Math.max(Math.max(leftInfo.d, rightInfo.d), (leftInfo.ht + rightInfo.ht + 1));
        int ht = Math.max(leftInfo.ht, rightInfo.ht + 1);

        return new Info(diam, ht);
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

        System.out.println(diameter(root).d);
        System.out.println(diameter(root).ht);

    }

}
