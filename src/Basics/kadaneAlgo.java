package Basics;

public class kadaneAlgo {
    public static int kadane(int[] arr){
        int currentSum = arr[0];
        int maxSoFar = arr[0];

        for(int i = 1;i < arr.length; i++){
            currentSum = Math.max(arr[i], currentSum+arr[i]);
            maxSoFar = Math.max(currentSum,maxSoFar);
        }
        return maxSoFar;
    }

    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(kadane(arr));
        for(int num:arr){
            System.out.print(num);
        }
    }
}
