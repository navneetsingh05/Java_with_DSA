package Heaps;

import java.util.PriorityQueue;

public class kthSmallestElement {
    public static void main(String[] args) {
        int[] arr = {3,4,5,-5,6,-6,-3,8,9};
        int k = 4;
        //minHeap
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int ele : arr){
            pq.add(ele);
        }
        for(int i=1; i<=k-1; i++){
            pq.remove();
        }
        System.out.println(pq.peek());
    }
}
