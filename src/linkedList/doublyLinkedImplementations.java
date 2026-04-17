package linkedList;

class dNode{
    int val;
    dNode next;
    dNode prev;
    dNode(int val){
        this.val = val;

    }
}

class Dll{
    dNode head;
    dNode tail;
    int size;
    void display(){
        dNode temp = head;
        while(temp!=null){
            System.out.print(temp.val+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
    void insertAtTail(int val){
        dNode temp = new dNode(val);
        if(size==0) head = tail= temp;
        else{
            tail.next = temp;
            temp.prev = tail; // extra
            tail = temp;
        }
        size++;
    }
    void insertAtHead(int val){
        dNode temp = new dNode(val);
        if(size==0) head = tail= temp;
        else{
            temp.next = head;
            head.prev = temp; // extra
            head = temp;
        }
        size++;
    }
}
public class doublyLinkedImplementations {
    public static void print(dNode head){
        dNode temp = head;
        while(temp!=null){
            System.out.print(temp.val+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void printReverse(dNode tail){
        dNode temp = tail;
        while(temp!=null){
            System.out.print(temp.val+ " ");
            temp = temp.prev;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Dll list = new Dll();
        list.display();
        list.insertAtTail(10);
        list.insertAtTail(20);
        list.insertAtTail(30);
        list.display();
        list.insertAtHead(60);
        list.display();

    }
}
