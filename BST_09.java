/* Convert BST(unbalanced) to a balanced(minm possible height) BST
 * 
 * time complexity= O(n)
 */
import java.util.ArrayList;

public class BST_09 {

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

    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void store_Inorder(Node root, ArrayList<Integer> inorder) {
        if (root == null) {
            return;
        }
        store_Inorder(root.left, inorder);
        inorder.add(root.data);
        store_Inorder(root.right, inorder);
    }

    public static Node CreateBST(ArrayList<Integer> inorder, int st, int end) {
        if (st > end) {
            return null;
        }
        int mid = (st + end) / 2;

        Node root = new Node(inorder.get(mid));
        root.left = CreateBST(inorder, st, mid - 1);
        root.right = CreateBST(inorder, mid + 1, end);
        return root;

    }

    public static Node convert_BalancedBST(Node root) {
        // inorder sequence

        ArrayList<Integer> inorder = new ArrayList<>();
        store_Inorder(root, inorder);

        return CreateBST(inorder, 0, inorder.size() - 1);
    }

    public static void main(String[] args) {
        Node root = new Node(8);

        root.left = new Node(6);
        root.left.left = new Node(5);
        root.left.left.left = new Node(3);

        root.right = new Node(10);
        root.right.right = new Node(11);
        root.right.right.right = new Node(12);
        /* 
         * 
         * 
         *                (given BST)
         *                    8
         *                   / \
         *                  6   10
         *                 /      \ 
         *                5        11
         *               /           \
         *              3             12
         * 
         * 
         * 
         *              (expected BST)
         *                    8
         *                   / \ 
         *                  5   11
         *                 / \  / \
         *                3  6 10  12
         * 
         * 
         * 
         * 
         * 
         * 
         * 
         */

        preorder(root);
        System.out.println();
        root = convert_BalancedBST(root);
        System.out.println();
        preorder(root);
    }

}
