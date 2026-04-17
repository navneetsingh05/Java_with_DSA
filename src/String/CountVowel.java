package String;

import java.sql.SQLOutput;
import java.util.Scanner;

public class CountVowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String s = sc.nextLine();
        int n = s.length();
        int count = 0;
        for(int i =0; i<n; i++){
            char ch = s.charAt(i);
            if(isVowel( ch )) count++;
        }
        System.out.println("Total vowel is : "+count);
        System.out.println("abc"+10+20);
    }
    public static boolean isVowel(char ch){
        if(ch == 'a' || ch == 'A') return true;
        if(ch == 'i' || ch == 'I') return true;
        if(ch == 'e' || ch == 'E') return true;
        if(ch == 'o' || ch == 'O') return true;
        return ch == 'u' || ch == 'U';
    }
}
