package Array;

import java.util.Scanner;

public class FirstRepeatingNumber {
    static int firstRepeatingNumber(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for(int j=i+1; j<n; j++){
                if(arr[i]==arr[j]){
                    return arr[i];
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int [] arr = new int[n];

        System.out.print("Enter "+n+ " Elements ");
        for(int i =0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("First Repeating Number : "+firstRepeatingNumber(arr));
    }
}
