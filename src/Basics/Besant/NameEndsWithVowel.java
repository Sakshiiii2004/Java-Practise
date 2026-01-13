package Basics.Besant;

import java.util.Scanner;
public class NameEndsWithVowel {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter person's name: ");
            String name = sc.nextLine().trim();

            // get last character
            char lastChar = name.charAt(name.length() - 1);

            // convert to lowercase for easy comparison
            lastChar = Character.toLowerCase(lastChar);

            if (lastChar == 'a' || lastChar == 'e' || lastChar == 'i' ||
                    lastChar == 'o' || lastChar == 'u') {
                System.out.println("The name ends with a vowel.");
            } else {
                System.out.println("The name does not end with a vowel.");
            }

            sc.close();
        }
    }


