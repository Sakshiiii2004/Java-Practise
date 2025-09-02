package Basics;

import java.util.Scanner;

public class compoundInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Do you want to calculate Compound Interest(y/n): ");
        char ch = sc.next().charAt(0);
        while(ch == 'y' || ch == 'Y'){
            System.out.println("Enter the values of P, N, R: ");
            float P = sc.nextInt();
            float N = sc.nextInt();
            float R = sc.nextInt();
            double amount = P * Math.pow((1 + R/100),N);
            double ci = amount - P;
            System.out.println("Compound Interest is: "+ci);
            System.out.println("Total amount after "+N+" years is: "+amount);
            System.out.println("Do you want to calculate again?(y/n): ");
            ch = sc.next().charAt(0);
        }
        System.out.println("Program ended!!");
    }
}
