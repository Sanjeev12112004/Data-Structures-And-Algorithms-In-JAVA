/* ADD First (Add in linked list)
 * ADD Last  (Add in linked list)
    */

public class LinkedList01 {

    public class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;// Initialize next as null
        }
    }

    public static Node head;
    public static Node tail;

    public void addFirst(int data) {// static esliye nahi kyuki object ke help sa call ho rahahai, eit
                                       // either static or non-static dono call ho sakta hain
        // step1 create new node
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        // step2 connect new node to head
        newNode.next = head;//link

        //step3
        head = newNode;//head points to new node
    }

    public void addLast(int data) {
        Node newNode = new Node(data);// step1 create new node
        if (head == null) {// by convention head ko maake chalte hain baaki tail null ho to bhi ll empty hai
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
        
    }

    public static void main(String[] args) {
        LinkedList01 ll = new LinkedList01();// Create an instance of LinkedList01
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4);
    }
       

}
