package Sorting;

public class BubbleSorting {
    public static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+ " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] arr = {5,1,2,4,3};
        int n = arr.length;
        print(arr);
        for (int j = 0; j < n- 1; j++){
              for(int i =0; i<n-j-1; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
        print(arr);
    }
}
