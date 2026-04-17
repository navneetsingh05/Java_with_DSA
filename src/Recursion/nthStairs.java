package Recursion;

import java.util.Scanner;

public class nthStairs {
    public static int stair(int n ){
        // nth stairs 1 or 3 jump allowed
//        if(n == 0) return 1;
//        if(n < 0) return 0;
//        return stair(n-1) + stair(n-3);

        // nth stairs 1 or 2 jump allowed
        if(n <= 2) return n;
        return stair(n-1) + stair(n-2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // find no. of to reach nth stairs if 1 or 2 jump at time allowed
        System.out.println("Enter the stairs: ");
        int n = sc.nextInt();
        System.out.println(stair(n));
    }
}
