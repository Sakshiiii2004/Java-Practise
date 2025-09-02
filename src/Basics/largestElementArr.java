package Basics;

import java.util.Scanner;

public class largestElementArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of elements ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int count = 0;

        System.out.println("Enter the value of elements: ");
        while(count < n){
            if(sc.hasNextInt()){
                arr[count] = sc.nextInt();
                count++;
            }
            else{
                System.out.println("enter an valid input: ");
                sc.next();
            }
        }
        int largest = arr[0];
        for(int i=1; i < n; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        System.out.println("Largest element in an array: "+ largest);
    }
}
