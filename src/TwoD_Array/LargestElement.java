package TwoD_Array;

public class LargestElement {
    public static void main(String[] args) {
        int[][] arr = {{2,4,8},{23,45,46},{32,12,67}};
        int mx = Integer.MIN_VALUE;
        int sum =0;

        //Find the largest Element
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                mx =Math.max(mx,arr[i][j]);
            }
        }

         // Sum of Array Element
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
            }
        }


        System.out.println("Largest Element: "+mx);
        System.out.print("Sum of 2D array Element: "+sum);
    }
}
