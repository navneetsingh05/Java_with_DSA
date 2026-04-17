package MergeAndQuickSorting;

public class mergeTwoSortedArray {
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print (ele+" ");
        }
        System.out.println();
    }
    public static void merged(int[] a, int[] b, int[] c){
        int i=0, j=0, k=0;
        while(i<a.length && j < b.length ){
            if(a[i] <= b[j]) c[k++] = a[i++];
            else c[k++] = b[j++];
        }
        while(i<a.length) c[k++]= a[i++];
        while(j<b.length) c[k++] = b[j++];
    }
    public static void main(String[] args) {
        int[] a= {10,20,40,60,80};
        int[] b= {30,50,55,70};
        int[] c = new int[a.length + b.length];

        merged(a,b,c);
       print(c);

    }
}
