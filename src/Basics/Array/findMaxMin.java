package Basics.Array;

public class findMaxMin {
    public static int setMini(int[] arr, int N){
        int Mini = Integer.MAX_VALUE;
        for(int i=0; i < N; i++){
            if(arr[i] < Mini){
                Mini = arr[i];
            }
        }
        return Mini;
    }
    public static int setMaxi(int[] arr, int N){
        int Maxi = Integer.MIN_VALUE;
        for(int i=0; i < N; i++){
            if(arr[i] > Maxi){
                Maxi = arr[i];
            }
        }
        return Maxi;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int N = arr.length;

        int min = setMini(arr,N);
        System.out.println("Minimum element is: "+ min);
        int max = setMaxi(arr, N);
        System.out.println("Max is : "+max );
    }
}
