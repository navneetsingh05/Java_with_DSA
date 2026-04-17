package Stacks;

import java.util.Stack;
public class basicOfStack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(23);
        st.push(12);
        st.push(11);
        st.push(25);
        st.push(56);
        st.push(32);
        st.push(21);

        System.out.println(st.peek()) ;
        System.out.println(st);
        System.out.println("size is : "+st.size());

        while(st.size()>3){
            st.pop();
        }
        System.out.println(st.peek());
        System.out.println(st);



    }
}
