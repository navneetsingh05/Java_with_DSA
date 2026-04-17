package String;

import java.util.Arrays;
import java.util.Scanner;

public class SortingString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word: ");
        String s = sc.nextLine();

        char[] arr =s.toLowerCase().toCharArray();


        Arrays.sort(arr);
        for(char ele: arr){
            System.out.print(ele);
        }
        System.out.println();

   }
}
//        StringBuilder s = new StringBuilder(sc.nextLine());
//        char[] arr =s.toString().toCharArray();