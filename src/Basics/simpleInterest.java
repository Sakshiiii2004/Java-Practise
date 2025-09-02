package Basics;

import java.util.Scanner;

public class simpleInterest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Do you want to calculate Simple interest? (y/n): ");
        char ch = sc.next().charAt(0);
        while (ch == 'y' || ch == 'Y') {
            System.out.println("Enter value of P, N, R: ");
            float P = sc.nextFloat();
            float N = sc.nextFloat();
            float R = sc.nextFloat();
            float si = (P * N * R) / 100;

            System.out.println("Simple Interest is: " + si);
            System.out.println("Do you want to calculate again? (y/n): ");
            ch = sc.next().charAt(0);
        }
        System.out.println("Program ended!!");
    }
}
