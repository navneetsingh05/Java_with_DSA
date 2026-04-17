package TwoD_Array;

import java.util.Scanner;

public class FindTranpose {
    static void printMatrix(int[][] matrix){
        for(int i=0; i< matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                System.out.print(matrix[i][j]+ " ");
            }
            System.out.println();
        }
    }

    static int[][] findTranspose(int[][] matrix, int r, int c){

        int[][] ans = new int[c][r];

        for(int i=0; i<c; i++){
            for(int j=0; j<r; j++){
                ans[i][j] = matrix[j][i];
            }
        }
        return ans;
    }


    static void tranposeInPlace(int[][] matrix ,int r, int c){
        for(int i =0; i<r; i++){
            for(int j=i; j<c; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

     
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and number columns");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] matrix = new int[r][c];
        int totalElements = r * c;

        System.out.println("Enter "+ totalElements+ " Elements");
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        System.out.println("Input Matrix ");
        printMatrix(matrix);

        System.out.println("Tranpose Matrix");
//        tranposeInPlace(matrix,r,c);
//        printMatrix(matrix);
        int[][] ans = findTranspose(matrix,r,c);
         printMatrix(ans);

    }
}
//import java.util.Scanner;
//
//public class MultiplicationMatrix {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int rows = sc.nextInt();
//        int cols = sc.nextInt();
//
//        int[][] arr = new int[rows][cols];
//        int[][] trans = new int[cols][rows];  // transpose matrix size
//
//        // input matrix
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                arr[i][j] = sc.nextInt();
//            }
//        }
//
//        // print original matrix
//        System.out.println("Original Matrix:");
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                System.out.print(arr[i][j] + " ");
//            }
//            System.out.println();
//        }
//
//        // transpose logic
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                trans[j][i] = arr[i][j];  // swap row & column
//            }
//        }
//
//        // print transpose matrix
//        System.out.println("Transpose Matrix:");
//        for (int i = 0; i < cols; i++) {
//            for (int j = 0; j < rows; j++) {
//                System.out.print(trans[i][j] + " ");
//            }
//            System.out.println();
//        }
//    }
//}
//
//
