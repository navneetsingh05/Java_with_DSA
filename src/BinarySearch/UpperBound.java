package BinarySearch;

public class UpperBound {
    public static void main(String[] args) {
        int[] arr= {10,20,23,46,46,55,58,58,78,98};
        int n = arr.length;
        int target = 46;
        int lo= 0, hi=n-1;
        int lb =n;
        while (lo <= hi){
            int mid = lo+ (hi - lo)/2;
            if(arr[mid] > target){
                lb = Math.min(lb, mid);
                hi = mid -1;
            }else lo = mid+1;
        }
        System.out.println("Index: "+ lb);
    }
}
