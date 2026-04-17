package Trees;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val= val;
    }
}
public class NodeOfTree {
    public static void main(String[] args) {
        Node a = new Node( 1 );
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(42);
        Node e = new Node(5);
        Node f = new Node(6);

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.right = f;
        display(a);
        System.out.println();
        System.out.print(sum(a));
        System.out.println();
        System.out.println("product: "+product(a));
        System.out.println(max(a));
        System.out.println("Size : " +size(a));
        System.out.println("Levels: "+ levels(a));

    }
    private static int product(Node root){
        if(root == null ) return 1;
        int pr = root.val * product(root.left) * product(root.right);
        return pr;
   }

    private static int sum(Node root){
        if(root == null ) return 0;
        int sum = root.val + sum(root.left) + sum(root.right);
        return sum;
    }

    private static int size(Node root){
        if(root == null ) return 0;
        return 1 +size(root.left)+size(root.right);
    }

    private static int levels(Node root){
        if(root == null ) return 0;
        return 1 + Math.max(levels(root.left) ,levels( root.right));
    }

    private static int max(Node root){
        if(root == null ) return Integer.MIN_VALUE;
        return  Math.max(root.val, Math.max(max(root.left),max(root.right)));
    }

    private static void display(Node root){
        if(root == null ) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);

    }
}
