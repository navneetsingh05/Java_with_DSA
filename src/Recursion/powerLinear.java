package Recursion;

import java.util.Scanner;

public class powerLinear {
    public static int power(int a, int b){ // TC = O(n)
        if(b== 0) return 1;
        return a * power(a,b-1);
    }
    public static int pow(int a, int b){ // fast method Tc = O(log b)
        if(b== 0) return 1;
         int ans = pow(a,b/2);
         if(b%2==0) return  ans * ans;
         else return ans * ans * a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base: ");
        int a = sc.nextInt();
        System.out.print("Enter the power: ");
        int b = sc.nextInt();
        System.out.println(a+" raised to the power "+b+" is : "+pow(a,b));
    }
}
