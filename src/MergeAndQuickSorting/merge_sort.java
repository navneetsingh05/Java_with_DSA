package MergeAndQuickSorting;
import java.util.Scanner;
public class merge_sort {
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print (ele+" ");
        }
        System.out.println();
    }
    public static void merge(int[] a, int[] b, int[] c){
        int i=0, j=0, k=0;
        while(i<a.length && j < b.length ){
            if(a[i] <= b[j]) c[k++] = a[i++];
            else c[k++] = b[j++];
        }
        while(i<a.length) c[k++]= a[i++];
        while(j<b.length) c[k++] = b[j++];
    }
    public static void mergeSort(int[] arr){
        int n = arr.length;
        if(n==1) return; // base case
        int[] a = new int[n/2];
        int[] b = new int[n-n/2];
        // copy pasting
        System.arraycopy( arr, 0, a, 0, n / 2 );
        if (n - n / 2 >= 0) System.arraycopy( arr, 0 + n / 2, b, 0, n - n / 2 );
        //magic
        mergeSort(a);
        mergeSort(b);
        // merge them 'a' and 'b'
        merge(a,b,arr);

    }
    public static void main(String[] args) {
        int[] arr = {90,70,56,22,67,45,89,65};
        print(arr);
        mergeSort(arr);
        print(arr);
    }
}
