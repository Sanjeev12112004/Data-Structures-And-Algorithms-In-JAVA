/* Doubly LinkedList   addFirst and removeFirst */

public class LinkedList17 {

    public class Node {

        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    //Print Double LL
    public void Print() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "<->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    //addFirst
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    //remove First

    public int removeFirst() {
        if (head == null) {
            System.out.println("List is empty");
            return Integer.MIN_VALUE;
        }
        if (size == 1) {
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        int val = head.data;
        head = head.next;
        head.prev = null;//update prev of new head to null
        size--;
        return val;

    }

    public static void main(String[] args) {

        // This is a doubly linked list with 5 nodes
        // class name bhale linkedlis17 hai
        // hai pr doubly likha esliye
        // takki sequence mein saria code rhe
        LinkedList17 dll = new LinkedList17();
        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);
        dll.Print();
        System.out.println(dll.size);
        // dll.addFirst(10);
        // dll.Print();

        dll.removeFirst();
        dll.Print();
        System.out.println(dll.size);

        dll.removeFirst();
        dll.Print();
        System.out.println(dll.size);

    }

}
