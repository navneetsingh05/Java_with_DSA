package linkedList;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
        this.next= null;
    }
}
public class ListNodeClass {
    public static void print(Node head){
        Node temp = head;
        while (temp!= null){
            System.out.println(temp.val);
            temp = temp.next;
        }
    }

    // display all node print recursion used
    public static void displayRecursive(Node head){
        if(head == null) return;
       // System.out.println(head.value+ " "); // first se print hoga
        displayRecursive(head.next);
        System.out.println(head.val+ " "); // last se print hoga
    }
    public static void main(String[] args) {
         Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(35);
        Node d = new Node(48);
        Node e = new Node(53);

        System.out.println(a); //print karne pe value ka address dega
        System.out.println(a.next); // default Null dega

        //linking
        a.next =b; // 10->20
        b.next = c; // 10->20->35
        c.next = d; // 10->20->35->45
         d.next = e; // 10->20->35->45->53

        // displaying all node
        displayRecursive(a);

//        System.out.println(a.value);
//        System.out.println(a.next.value);
//        System.out.println(a.next.next.value);
//        System.out.println(a.next.next.next.value);
//        System.out.println(a.next.next.next.next. value);




    }

}
