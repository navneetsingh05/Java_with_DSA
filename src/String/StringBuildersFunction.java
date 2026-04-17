package String;

import java.util.Scanner;

public class StringBuildersFunction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder s = new StringBuilder(sc.nextLine());
        System.out.println(s);
        s.setCharAt(2,'n');
        System.out.println(s);

//        StringBuilder sb = new StringBuilder();
//        System.out.println(sb.capacity());
//
//        StringBuilder ab = new StringBuilder("Navneet Singh");
//        System.out.println(ab);
//
//        System.out.println(ab.capacity());
//        System.out.println(ab.reverse());


    }
}
