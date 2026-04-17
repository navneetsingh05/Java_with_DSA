package Recursion;

import java.util.Scanner;

public class gcdRecursion {
    public static int gcd(int a , int b){
        if(b%a==0) return a; // base case
        return gcd(b%a, a);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number a: ");
        int a = sc.nextInt();
        System.out.print("Enter the number b: ");
        int b = sc.nextInt();

        System.out.print("Greatest Common Divisor: "+gcd(a,b));

    }
}
