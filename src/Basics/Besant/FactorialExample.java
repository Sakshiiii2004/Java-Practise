package Basics.Besant;
import java.util.Scanner;
    public class FactorialExample {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            // -------- Factorial using for loop --------
            long factFor = 1;
            for (int i = 1; i <= num; i++) {
                factFor = factFor * i;
            }
            System.out.println("Factorial using for loop: " + factFor);

            // -------- Factorial using while loop --------
            long factWhile = 1;
            int i = 1;
            while (i <= num) {
                factWhile = factWhile * i;
                i++;
            }
            System.out.println("Factorial using while loop: " + factWhile);
            sc.close();
        }
    }


