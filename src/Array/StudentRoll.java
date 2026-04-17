package Array;

import java.util.Scanner;

public class StudentRoll {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0 ; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0; i<arr.length; i++){
            if(arr[i] < 35){
                System.out.println("below 35 marks: "+arr[i]);
            }
        }
    }
}
