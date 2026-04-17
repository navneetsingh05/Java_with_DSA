package Array;

import java.util.Scanner;

public class TripletSum {

    static int threeSum(int [] arr,int target){
        int n = arr.length;
        int ans = 0;
        for(int i=0;i<n; i++){
            for(int j= i+1; j<n;j++){
                for(int k = j+1; k<n; k++){
                    if(arr[i]+arr[j]+arr[k]==target){
                        ans++;
                    }
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size array: ");
        int n = sc.nextInt();
        int [] arr = new int[n];

        System.out.print("Enter "+n+ " Elements: ");
        for(int i =0; i<n; i++){
            arr[i]= sc.nextInt();
        }
        System.out.print("Enter the TargetSum ");
        int target = sc.nextInt();

        System.out.print("Number of Triplet "+threeSum(arr, target));
    }

}


