package Recursion;

import java.util.Scanner;

public class binaryString {
    public static void printString(String s , int n){
        int m = s.length();
        if(m==n){
            System.out.println(s);
            return;
        }
        if(m==0 || s.charAt(m-1)=='0'){ //  aisa  binary number jo 1 ek sath nhi aana chaiye
            printString(s+0, n);
            printString(s+1,n);
        }
        else printString(s+0,n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        printString("",a);
    }
}
