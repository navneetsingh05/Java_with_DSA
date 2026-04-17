package Recursion;

import java.util.ArrayList;

public class subSets {
    static ArrayList<String> arr = new ArrayList<>(); // global
    public static void printSubSets(int i, String s, String ans){
        if(i == s.length()){
            arr.add(ans);
            return;
        }
        char ch = s.charAt(i);
        printSubSets(i+1,s,ans);
        printSubSets(i+1,s, ans+ch);
    }
    public static void main(String[] args) {
        String s = "abcd";
        arr = new ArrayList<>(); // reset
        printSubSets(0,s,"");
        System.out.print(arr);

    }
}
