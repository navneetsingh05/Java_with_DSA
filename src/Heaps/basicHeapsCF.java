package Heaps;

import java.util.PriorityQueue;

public class basicHeapsCF {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(9);
        System.out.println(pq+" "+pq.peek());
        pq.add(4);
        System.out.println(pq+" "+pq.peek());
        pq.add(8);
        System.out.println(pq+" "+pq.peek());
        pq.add(1);
        System.out.println(pq+" "+pq.peek());
        pq.remove();
        System.out.println(pq+" "+pq.peek());
        pq.add(6);
        System.out.println(pq+" "+pq.peek());


    }
}
