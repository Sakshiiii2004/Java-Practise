package Basics;

import java.util.Scanner;

public class perimeterRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Length and Breadth: ");
        float len = sc.nextFloat();
        float bred = sc.nextFloat();
        float result = 2 * len + 2 * bred;
        System.out.println("Perimeter of Rectangle is: "+result);
    }
}
