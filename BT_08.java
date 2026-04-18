/* Sum of nodes in given binary treee */

public class BT_08 {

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

    public static int Sum(Node root) {
        if (root == null) {
            return 0;
        }

        int left_sum = Sum(root.left);
        int right_sum = Sum(root.right);
        return (left_sum + right_sum + root.data);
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

        System.out.println(Sum(root));

    }

}
