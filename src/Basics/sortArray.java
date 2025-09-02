package Basics;

import java.util.Arrays;
import java.util.Scanner;

public class sortArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int count = 0;
        System.out.println("Enter the elements in array: ");
        while(count < n){
            if(sc.hasNextInt()){
                arr[count] = sc.nextInt();
                count++;
            }
            else{
                System.out.println("enter an valid integer: ");
                sc.next();
            }
        }
        Arrays.sort(arr);
        System.out.println("sorted using function: ");
        for(int num: arr){
            System.out.print(num+ " ");
        }
        //bubble sort
        for(int i=0; i < n-1; i++){
            for(int j = 0; j < n-i-1; j++){
                if(arr[j] > arr[j+1]){
                    int temp =  arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        System.out.println();
        System.out.println("Sorted array using bubble sort: ");
        for(int num: arr){
            System.out.print(num+" ");
        }
        sc.close();
    }
}
