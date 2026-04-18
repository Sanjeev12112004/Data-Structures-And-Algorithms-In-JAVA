/*  Zig Zag linked list -------------- medium level question
 * 
 * 1-2-3-4-5-null
 * 
 * output
 * 
 * 1-5-2-4-3-null
 */

public class LinkedList16 {

    public static class Node {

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

    public void add(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;
        while (i < (idx - 1)) {
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    private Node getMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;// middle node
    }

    public void zigzag() {
        Node mid = getMid(head);

        // reverse second half
        Node curr = mid.next;
        mid.next = null;

        Node prev = null;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        // alter merge or zig zag merge

        Node LH = head;
        Node RH = prev;
        Node NextL, NextR;

        while (LH != null && RH != null) {
            NextL = LH.next;
            LH.next = RH;
            NextR = RH.next;
            RH.next = NextL;

            // updation
            RH = NextR;
            LH = NextL;

        }
    }

    public static void main(String[] args) {
        LinkedList16 ll = new LinkedList16();
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.addLast(6);
        ll.Print();
        ll.zigzag();
        ll.Print();

    }

}
