package Basics.Array;

import java.util.Arrays;

public class kth_Smallest {
    public static int findKthSmallest(int[] arr, int k){
        Arrays.sort(arr);
        return arr[k-1];
    }

    public static void main(String[] args) {
        int[] arr = {4,2,5,7,4,1,8};
        System.out.print(findKthSmallest(arr, 3));
    }
}
