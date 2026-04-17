package Stacks;

public class arrayImplementationOfStack {
    public static class Stack{
        int[] arr = new int[10];
        int idx = 0;

        //push operation
        void push(int x){
            arr[idx] = x;
            idx++;
        }
         //peek operation
        int peek(){
            if(idx == 0){
                System.out.println("Stack is empty!");
                return -1;
            }
            return arr[idx-1];
        }
        //pop operation
        int pop(){
            if(idx == 0){
                System.out.println("Stack is empty!");
                return -1;
            }
            int top = arr[idx-1];
            arr[idx-1]= 0;
            idx--;
            return top;
        }

        //display operation
        void display(){
            for(int i=0; i<=idx-1; i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }

        //Size operation
        int size(){
            return idx;
        }
    }



    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(2);
        st.display();
        st.push(4);
        st.display();
        st.push(5);
        st.display();
        st.push(6);
        st.display();
        System.out.println("Size "+st.size());
        st.pop();
        st.display();
        System.out.println("Size "+st.size());
    }
}
