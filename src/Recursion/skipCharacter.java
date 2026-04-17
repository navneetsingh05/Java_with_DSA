package Recursion;

public class skipCharacter {
    public static void skip(int i, String s, String ans){
        if(i == s.length()) {
            System.out.print(ans);
            return;
        }
        if(s.charAt(i) !='a') ans += s.charAt(i);
        skip(i+1,s,ans);
    }
    public static void main(String[] args) {
        String s = "navneet kumar";
        skip(0,s,"");

    }
}
