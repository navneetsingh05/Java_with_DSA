package Array;

import java.util.Scanner;

public class SortSquare {
    static void printArray(int[] arr){
        for(int i=0; i< arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
    }
    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void reverse(int[] arr){
        int i=0,j=arr.length-1;
        while(i<j){
            swap(arr,i,j);
            i++;
            j--;
        }
    }

    static int[] squareArray(int[] arr){
        int n= arr.length;
        int left =0, right= n-1;
        int[] ans = new int[n];
        int k =0;
        while(left<= right){
            if(Math.abs(arr[left]) > Math.abs(arr[right])){
                ans[k++] = arr[left] * arr[left];
                left++;
            }else{
                ans[k++] = arr[right] * arr[right];
                right--;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size Array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter "+n+ " Elements: ");
        for(int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Original Array: ");
        printArray(arr);
       int[] ans = squareArray(arr);
        System.out.println();
        System.out.print("Sorted Array: ");
        reverse(ans);
        printArray(ans);
    }
}
