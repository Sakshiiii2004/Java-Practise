package Basics.Array;
import java.util.Arrays;
public class kthLargest {
    public static int findKthLargest(int[] arr, int k){
        Arrays.sort(arr);
        return arr[arr.length - k];
    }
    public static void main(String[] args) {
        int[] arr = {5,3,8,6,2,3};
        System.out.println(findKthLargest(arr,2));
    }
}
