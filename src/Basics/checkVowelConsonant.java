package Basics;

import java.util.Scanner;

public class checkVowelConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the letter to check: ");
        char ch = sc.next().toLowerCase().charAt(0);
        if (!Character.isLetter(ch)){
            System.out.println("Invalid input!! Enter a alphabet (A-Z or a-z): ");
        }
        else if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
            System.out.println(ch + " is a Vowel.");
        }
        else {
            System.out.println(ch + " is a Consonant.");
        }

    }
}
