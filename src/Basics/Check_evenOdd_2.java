package Basics;

import java.util.Scanner;

public class Check_evenOdd_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. to check whether it is evan or odd: ");
        int a = sc.nextInt();
        if (a %2 == 0){
            System.out.println("Number is even.");
        }
        else {
            System.out.println("Number is Odd.");
        }
    }
}
