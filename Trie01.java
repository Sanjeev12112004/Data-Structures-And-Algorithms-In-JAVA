/* Creating a trie */

public class Trie01 {
    static class Node {
        Node childrens[] = new Node[26];
        boolean eow = false;

        public Node() {
            for (int i = 0; i < 26; i++) {
                childrens[i] = null;
            }
        }
    }

    public static Node root = new Node();
    public static void main(String[] args) {
        String words[] = { "the", "a", "there", "their", "any", "thee" };
    }
    
}
