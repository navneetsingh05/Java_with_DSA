package Queue;

public class deQueueLLImplmentation {

    // Node class
    static class Node {
        int val;
        Node prev, next;

        Node(int val) {
            this.val = val;
            this.prev = null;
            this.next = null;
        }
    }

    // Deque class
    public static class DequeLL {

        Node head = null;
        Node tail = null;
        int size = 0;

        // insert front
        public void addFirst(int x) {
            Node temp = new Node(x);
            if (head == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head.prev = temp;
                head = temp;
            }
            size++;
        }

        // insert rear
        public void addLast(int x) {
            Node temp = new Node(x);
            if (tail == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                temp.prev = tail;
                tail = temp;
            }
            size++;
        }

        // delete front
        public int removeFirst() {
            if (head == null) {
                System.out.print("Deque Empty");
                return -1;
            }
            int x = head.val;
            head = head.next;

            if (head != null) {
                head.prev = null;
            } else {
                tail = null;
            }

            size--;
            return x;
        }

        // delete rear
        public int removeLast() {
            if (tail == null) {
                System.out.print("Deque Empty");
                return -1;
            }
            int x = tail.val;
            tail = tail.prev;

            if (tail != null) {
                tail.next = null;
            } else {
                head = null;
            }

            size--;
            return x;
        }

        // peek front
        public int peekFirst() {
            if (head == null) {
                System.out.print("Deque Empty");
                return -1;
            }
            return head.val;
        }

        // peek rear
        public int peekLast() {
            if (tail == null) {
                System.out.print("Deque Empty");
                return -1;
            }
            return tail.val;
        }
 // display
        public void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }
        public boolean isEmpty() {
            return size == 0;
        }
    }
    public static void main(String[] args) {
        DequeLL dq = new DequeLL();

        dq.addFirst(10);
        dq.addLast(20);
        dq.addLast(30);
        dq.addFirst(5);
        dq.display();
        dq.removeFirst();
        dq.display();


    }
}