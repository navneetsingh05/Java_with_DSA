package BinarySearch;

public class bs {
    public static void main(String[] args) {
        int[] arr ={10,15,21,34,81,105,180,500,614};
        int n = arr.length;
        int target = 21;
        int low= 0, high= n-1;
        boolean flag = false;
        while(low <= high){
            int mid = (low+ high)/2;
            if(arr[mid] < target){
                low = mid +1;
            } else if (arr[mid]> target) {
                high = mid - 1;
            } else if (arr[mid] == target) {
                flag = true; break;

            }
        }
        if(flag){
            System.out.println("Target present");
        }else{
            System.out.println("Target not found");
        }
    }
}
