package Sorting;

import java.util.Arrays;

public class BuiltInSorting {
    public static void main(String[] args) {
        int[] arr ={1,4,5,2,-6,-8,7};
        for(int ele : arr){
            System.out.print(ele+ " ");
        }
        System.out.println();
        Arrays.sort(arr);
        for(int ele: arr){
            System.out.print(ele+ " ");
        }
        System.out.println();
    }
}
