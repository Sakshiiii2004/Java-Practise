package Sorting;

public class SelectionSort {
    public static void SelectionSort(int arr[]) {

    }

    public static void printArray(int arr[]){
        for(int i=0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        int arr[] = {7,8,3,2,1};
        SelectionSort(arr);
    }
}
