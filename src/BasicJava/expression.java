package BasicJava;

import java.util.Arrays;
import java.util.Scanner;

public class expression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println(2-5*7/5*(4+5%2*7)-6);
//        int a = 7;
//        int b = 7;
//
//        System.out.println(a++);
//        System.out.println(++a);


//        int n = sc.nextInt();
//        int count = 0;
//        for(int i=0; i<=n; i++){
//            if(n>3){
//                n++;
//                count++;
//            }
//            n--;
//            System.out.println(count);
//        }


//        int num = 5;
//        int count = 0;
//        for(int i=0; i<num; i++){
//            if(num<3){
//                num++;
//                count++;
//            }
//            num--;
//        }
//        System.out.println(num);
//        System.out.println(count);

        int[] arr = {3,4,5,-6,-7,8,5,6,-6};
        //find the ascending order
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));


        //Find the maximum number
//        int max = Integer.MIN_VALUE;
//        for(int i=0; i<arr.length;i++){
//            if(arr[i]>max){
//                max = arr[i];
//            }
//        }
//        System.out.println(max);


        //find the how many positive and negative number
//        int positive = 0;
//        int negative = 0;
//        for(int i =0; i<arr.length; i++){
//            if(arr[i] >0){
//                positive++;
//            }else{
//                negative++;
//            }
//        }
//        System.out.println(positive);
//        System.out.println(negative);
    }
}
