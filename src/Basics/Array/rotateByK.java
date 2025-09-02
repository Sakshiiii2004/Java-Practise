package Basics.Array;

public class rotateByK {
    public static void reverse(int[] arr, int start, int end){
        while(start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static void rotateK (int[] arr, int k){
        int n = arr.length;
        k = k%n;

        reverse(arr, 0, n-1);
        reverse(arr, 0, k-1);
        reverse(arr, k,n-1);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k=2;
        rotateK(arr,k);
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}
