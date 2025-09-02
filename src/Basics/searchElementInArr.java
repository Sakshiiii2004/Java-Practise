package Basics;

import java.util.Scanner;

public class searchElementInArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of elements ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int count = 0;
        System.out.println("Enter the elements in an array: ");

        while(count < n){
            if(sc.hasNextInt()){
                arr[count] = sc.nextInt();
                count++;
            }
            else{
                System.out.println("Invalid input. Enter an Integer: ");
                sc.next();
            }
        }
        System.out.println("Enter element to search: ");
        int key = sc.nextInt();
        boolean found = false;
        for(int i=0; i<n; i++){
            if(arr[i] == key){
                System.out.println("Found at index: "+i);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("element not found");
        }
        sc.close();
    }
}
