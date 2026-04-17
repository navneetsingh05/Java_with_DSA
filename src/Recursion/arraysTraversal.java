package Recursion;

public class arraysTraversal {
    public static void print(int i , int[] arr){
        if(i == arr.length) return;
        System.out.print(arr[i]+" ");
        print(i+1, arr);
    }
    public static void main(String[] args) {
        int[] arr = {2,4,5,6,2,6,7,89,2,5,6};
        print(0,arr);
    }
}
