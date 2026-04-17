package Array;

import java.util.Scanner;

public class secondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {23,3,45,1,5,6,7,89,90};
        int largest = Integer.MIN_VALUE;
        int secondLargest1 = Integer.MIN_VALUE;
        for(int i =0; i<arr.length; i++){
            secondLargest1 = arr[i];
            largest = arr[i];
        }
        System.out.println(secondLargest1);
    }
}
