package Stacks;

import java.util.Scanner;
import java.util.Stack;

public class moveStackInSameOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer>  st = new Stack<>();
        System.out.println("Enter the number of insert: ");
        int n = sc.nextInt();
        System.out.println("Enter the Elements: ");
        for(int i=1; i<=n; i++){
            int x = sc.nextInt();
            st.push(x);
        }
        System.out.println(st);

        Stack<Integer> gt = new Stack<>();
        while(st.size()>0){     // reverse ka kaam krta hai
            gt.push(st.pop());
        }
        Stack<Integer> rt = new Stack<>();
        while(gt.size()>0){
            rt.push(gt.pop());
        }
        System.out.println(rt);

    }
}
