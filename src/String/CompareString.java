package String;

import javax.lang.model.element.NestingKind;

public class CompareString {
    public static void main(String[] args) {
        String s = "abcxyz";
        String a = "abc";
        String b = s;
        a = a + "xyz";
        System.out.println(s==a); // string me compare karne ke liye  "==" used nhi krte hai
        System.out.println(s.equals(a)); // string me compare krne ke liye .equals() used krte hai
    }
}
