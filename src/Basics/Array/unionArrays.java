package Basics.Array;

import java.util.HashSet;
import java.util.Set;

public class unionArrays {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,2,1,4};
        int[] arr2 = {4,3,2,1,1};
        Set<Integer> unionSet = new HashSet<>();
        for(int num:arr1) {
            unionSet.add(num);
        }
        for(int num: arr2){
            unionSet.add(num);
        }
        System.out.println("Union of arrays: ");
        for(int num: unionSet){
            System.out.print(num+" ");
        }

    }
}
