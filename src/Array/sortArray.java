package Array;

import java.util.Scanner;

public class sortArray {
    static void printArray(int[] arr){
        for (int i = 0; i< arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }
    static void swap(int[] arr , int i, int j){
        int temp = arr[i];
        arr[i]= arr[j];
        arr[j] = temp;
    }
    static void sortArrayByParity(int[] arr){
        int n = arr.length;
        int left = 0, right= n-1;
        while(left < right){
            if(arr[left] % 2 == 1 && arr[right] % 2 ==0){
                swap(arr,left, right);
                left++;
                right--;
            }
           if(arr[left]%2  == 0){
               left++;
           }
           if(arr[right] % 2 == 1){
               right--;
           }
        }

    }
//  static void sortzeroesAndOnes(int [] arr){
//        int n = arr.length;
//        int left = 0, right = n-1;
//        while(left < right){
//            if (arr[left] == 1 && arr[right]==0){
//                swap(arr,left,right);
//                left++;
//                right--;
//            }
//            if(arr[left]==0){
//                left++;
//            }
//            if(arr[right]==1){
//                right--;
//            }
//        }
//  }

//    static void sortzeroesAndOnes(int [] arr){
//        int n = arr.length;
//        int zeroes = 0;
//        for(int i =0; i<n; i++) {
//            if (arr[i] == 0) {
//                zeroes++;
//            }
//        }
//            // 0 to zeroes-1:0 zeroes to n-1:1
//            for(int i= 0; i< n; i++){
//                if(i < zeroes){
//                    arr[i]=0;
//                }else{
//                    arr[i]=1;
//                }
//            }
//    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of Array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter "+n+ " Elements: ");
        for (int i=0; i<n; i++){
            arr[i]= sc.nextInt();
        }

        System.out.print("Original Array: ");
        printArray(arr);
        sortArrayByParity(arr);  
//        sortzeroesAndOnes(arr);
        System.out.print("sorted Array: ");
        printArray(arr);
    }
}
