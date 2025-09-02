package Basics.Array;

public class sort01 {
    public static void sort(int[] arr){

        for(int i=0; i< arr.length; i++){
            for(int j=0; j< arr.length; j++){
                if(arr[i] < arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

    }

    public static void main (String[] args) {
        int[] arr = {0,2,1,0,2,1};
        sort(arr);
        for(int num: arr){
            System.out.print(num+" ");
        }

    }
}
