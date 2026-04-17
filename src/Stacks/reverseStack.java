package Stacks;

import java.util.Stack;

public class reverseStack {
    public static void pushAtBottom(Stack<Integer> st, int x){
        if(st.size()==0){
            st.push(x);
            return;
        }
        int top = st.pop();
        pushAtBottom(st,x);
        st.push(top);
    }
    public static void reversed(Stack<Integer> st){
        if(st.size() == 1) return;
        int top = st.pop();
        reversed(st);
        pushAtBottom(st,top);
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        System.out.println(st);
        reversed(st);
        System.out.println(st);

//        Stack<Integer> rt = new Stack<>();
//        while(st.size()>0){
//            rt.push(st.pop());
//        }
//        Stack<Integer> at = new Stack<>();
//        while(rt.size()>0){
//            at.push(rt.pop());
//        }
//        while(at.size()>0){
//            st.push(at.pop());
//        }
//
//        System.out.print(st+" ");
    }
}
