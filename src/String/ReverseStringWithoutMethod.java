package String;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ReverseStringWithoutMethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String input = sc.nextLine();

        StringBuilder sb = new StringBuilder();
        for(int i=input.length() - 1; i>=0; i--){
            sb.append(input.charAt(i));
        }
        System.out.println(sb);
    }
}
