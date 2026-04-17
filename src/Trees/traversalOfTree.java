package Trees;
import java.sql.SQLOutput;
import java.util.*;

public class traversalOfTree {
    //user input lene ka method
    public static Node buildTree(int[] arr) {
        if (arr.length == 0) return null;
        Node root = new Node(arr[0]);
        Queue<Node> q = new LinkedList<>();
        q.add(root);

        int i = 1;
        while (i < arr.length) {
            Node current = q.poll();
            if (i < arr.length) {
                current.left = new Node(arr[i++]);
                q.add(current.left);
            }
            if (i < arr.length) {
                current.right = new Node(arr[i++]);
                q.add(current.right);
            }
        }
        return root;
    }
    // preorder
    private static void preOrder(Node root){
        if(root == null ) return;
        System.out.print(root.val+" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    //inOrder
    private static void inOrder(Node root){
        if(root == null ) return;
        inOrder(root.left);
        System.out.print(root.val+" ");
        inOrder(root.right);
    }
    //postOrder
    private static void postOrder(Node root){
        if(root == null ) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val+" ");
    }

    private static void levelOrder(Node root){
        Queue<Node> q = new LinkedList<>();

        if(root != null) q.add(root);
        while (q.size()>0){
            Node front = q.remove();
            System.out.print(front.val+" ");
            if(front.left != null) q.add(front.left);
            if(front.right != null) q.add(front.right);
        }
        System.out.println();
    }

    private static void nThLevel(Node root,int level, int target){
        if(root == null ) return;
        if(level== target) {
            System.out.print(root.val+" ");
            return;
        }
        nThLevel(root.left,level+1,target);
        nThLevel(root.right,level+1,target);
    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("size of tree: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Node root = buildTree(arr);

        System.out.print("PreOrder: ");
        preOrder(root);
        System.out.println();
        System.out.print("inOrder: ");
        inOrder(root);
        System.out.println();
        System.out.print("postOrder: ");
        postOrder(root);
        System.out.println();
        System.out.print("levels of Order: ");
        levelOrder(root);
        System.out.print("Enter n: ");
       int p = sc.nextInt();
        nThLevel(root,1,p);



    }
}
