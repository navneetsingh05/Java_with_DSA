package MergeAndQuickSorting;

public class inversionCount {
    static int count;
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print (ele+" ");
        }
        System.out.println();
    }
    public static void inversion(int[] a,int[] b){
        int i =0, j=0;
        while(i<a.length && j<b.length){
            if(a[i] > b[j]){
                count += (a.length -i);
                j++;
            }
            else i++;
        }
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
        inversion(a,b);
        // merge them 'a' and 'b'
        merge(a,b,arr);


    }
    public static void main(String[] args) {
        int[] arr = {109,33,89,27,60,10,70};
        print(arr);
        mergeSort(arr);
        print(arr);
        System.out.println(count);
    }
}
