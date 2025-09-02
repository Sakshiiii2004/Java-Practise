package Basics;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class removeDuplicateElementArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the element in the array:");
        int count = 0;
        while(count < n){
            if(sc.hasNextInt()){
                 arr[count] = sc.nextInt();
                 count++;
            }
            else{
                System.out.println("Enter valid number: ");
                sc.next();
            }
        }
        int[] temp = new int[n];
        int newSize = 0;
        for(int i=0; i < n; i++){
            boolean isDuplicate = false;
            for(int j=0; j < newSize; j++){
                if(arr[i] == temp[j]){
                    isDuplicate = true;
                    break;
                }
            }
            if(!isDuplicate){
                temp[newSize++] = arr[i];
            }

        }
        System.out.println("Array after removing duplicates: ");
        for(int i=0; i<newSize; i++){
            System.out.print(temp[i]+" ");
        }

        Set<Integer> set = new LinkedHashSet<>();
        for(int num: arr){
            set.add(num);
        }
        System.out.println();
        System.out.println("Array Using Set: ");
        for(int num: set){
            System.out.print(num+" ");
        }
        sc.close();
    }
}
