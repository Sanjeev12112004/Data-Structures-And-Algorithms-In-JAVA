/* Implementation of circular queue using array  yaha par saari operations O(1) mein hai toh ye achi baat hai*/

public class Queue02 {

    static class Queue {

        static int arr[];
        static int size;
        static int rear;
        static int front;

        Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }

        // isEmpty()
        public static boolean isEmpty() {
            return (rear == -1 && front == -1);
        }

        // isFull()
        public static boolean isFull() {
            return (rear + 1) % size == front;
        }
        // add()

        public static void add(int data) {
            if (isFull()) {
                System.out.println("Queue is full");
                return;
            }
            if (front == -1) {
                front = 0;// front ko update krna hoga pahle barr insert ke time par
            }
            rear = (rear + 1) % size;
            arr[rear] = data;
        }

        //remove()
        public static int remove() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int result = arr[front];// front ko update krna hoga pahle barr remove ke time par

            // last element ko delete krte time front aur rear ko 0 bananan hoga
            if (rear == front) {
                rear = front = -1;// last element ko delete krte time front aur rear ko 0 bananan hoga
            } else {
                front = (front + 1) % size;// front ko update krna hoga pahle barr remove ke time par

            }
            return result;
        }

        // peek()
        public static int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[front];
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(3);
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove());
        q.add(4);
        System.out.println(q.remove());
        q.add(5);

        System.out.println();
        System.out.println();

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }

}
