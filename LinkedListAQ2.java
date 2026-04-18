/* Question 2 swapping of given nodes values */

public class LinkedListAQ2 {

    public class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void Print() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void Replace(int k1, int k2) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node node1 = null;
        Node node2 = null;
        Node temp = head;

        while (temp != null) {
            if (temp.data == k1) {
                node1 = temp;
            } else if (temp.data == k2) {
                node2 = temp;
            }
            temp = temp.next;
        }

        if (node1 != null && node2 != null) {
            int t = node1.data;
            node1.data = node2.data;
            node2.data = t;
        } else {
            System.out.println("One or both values not found in the list");
        }
    }

    public static void main(String[] args) {
        LinkedListAQ2 ll = new LinkedListAQ2();
        ll.addFirst(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addFirst(1);

        ll.Print();
        int k1 = 1;
        int k2 = 4;
        ll.Replace(k1, k2);

        ll.Print();

    }
}
