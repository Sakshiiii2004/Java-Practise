package Basics;

import java.util.Scanner;

public class decimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the decimal number: ");
        int decimal = sc.nextInt();
        int num = decimal;
        String binary = "";
        while(decimal > 0) {
            int rem = decimal % 2;
            binary = rem + binary;
            decimal = decimal / 2;
        }
            System.out.println("Binary of " + num + " is: " + binary);

    }
}
