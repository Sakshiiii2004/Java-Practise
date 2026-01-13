package Basics.Besant;
import java.util.Scanner;

    public class DigitCheck {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            // make number positive to handle negative inputs
            num = Math.abs(num);

            if (num >= 1000 && num <= 9999) {
                System.out.println("The number is a four-digit number.");
            }
            else if (num >= 10000 && num <= 99999) {
                System.out.println("The number is a five-digit number.");
            }
            else if (num >= 100000 && num <= 999999) {
                System.out.println("The number is a six-digit number.");
            }
            else {
                System.out.println("None of the above.");
            }
            sc.close();
        }
    }


