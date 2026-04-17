package Sorting;

public class CheckIfArrayIsSortedOrNot {
    public static void main(String[] args) {
        int[] arr = {2,3,4,1,5,7,9};
        int n = arr.length;
        boolean flag = true; // true means Sorted
        for(int i =0; i<n-1; i++){
            if (arr[i] > arr[i + 1]) {
                flag = false; // flag means unsorted
                break;
            }
        }
        if(flag){
            System.out.println("Sorted");
        }else{
            System.out.println("Unsorted");
        }
    }
}
