package TwoD_Array;

import java.util.Scanner;

public class SpiralOrder {
    static void printMatrix(int[][ ] matrix){
        for(int i =0; i<matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    static void printSpiralOrder(int[][] matrix, int r, int c) {
        int topRow = 0, bottomRow = r - 1;
        int leftCol = 0, rightCol = c - 1;
        int totalElements = 0;
        int total = r * c;

        while (totalElements < total) {
            // topRow --> leftColumn  to rightColumn
            for (int j = leftCol; j <= rightCol && totalElements < total; j++) {
                System.out.print(matrix[topRow][j] + " ");
                totalElements++;
            }
            topRow++;

            // rightColumn --> topRow to bottomRow
            for (int i = topRow; i <= bottomRow && totalElements < total; i++) {
                System.out.print(matrix[i][rightCol] + " ");
                totalElements++;
            }
            rightCol--;

            // bottomRow --> rightColumn to leftColumn
            for (int j = rightCol; j >= leftCol && totalElements < total; j--) {
                System.out.print(matrix[bottomRow][j] + " ");
                totalElements++;
            }
            bottomRow--;

            // leftColumn --> bottomRow to topRow
            for (int i = bottomRow; i >= topRow && totalElements < total; i--) {
                System.out.print(matrix[i][leftCol] + " ");
                totalElements++;
            }
            leftCol++;
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of row and column of matrix: ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] matrix = new int[r][c];
        int total = r * c;

        System.out.println("Enter "+ total+ " value");
        for(int i =0; i < r; i++){
            for(int j =0; j < c; j++){
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Input matrix");
        printMatrix(matrix);

        System.out.println("Spiral Order:");
        printSpiralOrder(matrix,r,c);

    }
}
