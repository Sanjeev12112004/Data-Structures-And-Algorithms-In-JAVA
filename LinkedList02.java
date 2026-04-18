/* how to print a linkedlist */

public class LinkedList02 {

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

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void Print() {// head is there so no need pass parameter any for printing
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "-> ");
            temp = temp.next;// move to next node   
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedList02 ll = new LinkedList02();
        ll.Print();
        ll.addFirst(2);
        ll.Print();
        ll.addFirst(1);
        ll.Print();
        ll.addLast(3);
        ll.Print();
        ll.addLast(4);
        ll.Print();

    }
}
