package Array;

public class Swap {
    static  void swapWithoutTemp(int a, int b ){
        System.out.println("values before Swap");
        System.out.println("values a : "+a);
        System.out.println("values b : "+b);

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("values After Swap");
        System.out.println("values a : "+a);
        System.out.println("values b : "+b);
    }
    static void swap(int a, int b){
        System.out.println("values before Swap");
        System.out.println("values a : "+a);
        System.out.println("values b : "+b);

        int temp = a;
        a = b;
        b = temp;
        System.out.println("values After Swap");
        System.out.println("values a : "+a);
        System.out.println("values b : "+b);
    }
    public static void main(String[] args) {
        int a = 9;
        int b = 3;
       swap(a,b);
       swapWithoutTemp(a,b);
    }
}
