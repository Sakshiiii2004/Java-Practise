package Basics;

import java.util.HashSet;
import java.util.Scanner;

public class binaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the binary number: ");
        String binary = sc.nextLine();
        int decimal = 0;
        int value = 1;
        //int power = 0;
        for(int i = binary.length()-1; i >= 0; i--){
            char bit = binary.charAt(i);
            if(bit == '1'){
                //decimal = decimal+ (int)Math.pow(2,power);
                decimal = decimal + value;
            }
            //power++;
            value = value * 2;
        }
        System.out.println("Decimal of "+binary+" is: "+decimal);
    }

    public static class checkDuplicate {
        public boolean containsDuplicate(int[] nums) {
            HashSet<Integer> seen = new HashSet<>();
            for(int num:nums){
                if(seen.contains(num)){
                    return true;
                }
                seen.add(num);
            }
            return false;
        }
    }
}
