package Array;

import java.util.Scanner;

public class FindSecondNumber {
    static int findMax(int[]arr){
        int mx =Integer.MIN_VALUE;
        int n = arr.length;
        for(int i=0; i<n; i++){
            if(arr[i]>mx){
                mx = arr[i];
            }
        }
        return mx;
    }
    static int findSecondNumber(int[] arr){
        int mx = findMax(arr);
        int n = arr.length;
        for(int i=0; i<n; i++){
            if(arr[i]==mx){
                arr[i]=Integer.MIN_VALUE;
            }
        }
        int secondMAx = findMax(arr);
        return secondMAx;
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size array: ");
        int n = sc.nextInt();
        int []arr = new int[n];

        System.out.print("Enter "+n+ " Elements");
        for (int i =0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Second number max "+findSecondNumber(arr));

    }
}
