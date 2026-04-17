package linkedList;

class SLL{
    Node head;
    Node tail;
    int size;

    void insertAtTail(int val){
        Node temp = new Node(val);
        if(head== null) head=tail=temp;
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    void insertAtHead(int val){
        Node temp = new Node(val);
        if(head== null) head=tail=temp;
        else{
            temp.next = head;
            head = temp;
        }
        size++;
    }
    void insert(int idx, int val){
        if(idx==0){   // base case
            insertAtHead(val);
            return;
        }
        if(idx==size){ // base case
            insertAtTail(val);
            return;
        }
        if(idx>size){  // base case
            System.out.println("invalid index!!");
            return;
        }
        Node temp = new Node(val);
        Node x = head;
        for(int i=1; i<=idx-1; i++){
            x = x.next;
        }
        temp.next = x.next;
        x.next = temp;
        size++;
    }
    int get(int idx){
        if(idx == size-1) return tail.val;
        if(idx>= size || idx<0){
            System.out.println("invalid index!");
            return -1;
        }
        Node temp = head;
        for(int i =1; i<=idx; i++){
            temp = temp.next;
        }
        return temp.val;
    }
    void set(int idx, int val){
        if(idx==size-1){
            tail.val = val;
        }
        if(idx>= size || idx<0){
            System.out.println("invalid index!");
        }
        Node temp = head;
        for(int i =1; i<= idx; i++){
            temp = temp.next;
        }
        temp.val = val;
    }
    void deleteAtHead() throws Error{
        if(head== null)  throw new Error("list Empty");
        head = head.next;
        size--;
    }
    void delete(int idx) throws Error{
        if(idx == 0){
            deleteAtHead();
            return;
        }
        if(head == null) throw new Error("List is Empty");
        if(idx<0 || idx>=size) throw new Error("List is Empty");
        Node temp = head;
        for(int i =1; i<=idx-1; i++){
            temp = temp.next;
        }
        if(temp.next == tail) tail = temp;
        temp.next = temp.next.next;
        size--;
    }
    void display(){
        Node temp = head;
        while(temp!= null){
            System.out.print(temp.val+ " ");
            temp = temp.next;
        }
        System.out.println();
    }
    void size(){
        System.out.println("size: "+size);
    }

}

public class implementationLL {
    public static void main(String[] args) {
        SLL list = new SLL();
        list.insertAtTail(10);
        list.insertAtTail(30);
        list.insertAtTail(39);
        list.insertAtTail(23);
 

        list.size();
        list.display();

        list.insertAtHead(34);
        list.display();

        list.insert(3,67);
        list.display();

        System.out.println(list.get(2));

        list.set(3,5);
        list.display();

        list.deleteAtHead();
        list.display();
        list.size();
        list.delete(2);
        list.display();
        list.size();
        list.delete(3);
        list.display();


    }
}
