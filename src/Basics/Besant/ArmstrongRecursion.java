package Basics.Besant;
import java.util.Scanner;

    public class ArmstrongRecursion {

        // Recursive method to calculate power
        static int power(int base, int exp) {
            if (exp == 0)
                return 1;
            return base * power(base, exp - 1);
        }

        // Recursive method to calculate Armstrong sum
        static int armstrongSum(int num, int digits) {
            if (num == 0)
                return 0;

            int digit = num % 10;
            return power(digit, digits) + armstrongSum(num / 10, digits);
        }

        // Method to count digits
        static int countDigits(int num) {
            if (num == 0)
                return 0;
            return 1 + countDigits(num / 10);
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            int digits = countDigits(num);
            int result = armstrongSum(num, digits);

            if (result == num) {
                System.out.println("The number is an Armstrong number.");
            } else {
                System.out.println("The number is not an Armstrong number.");
            }

            sc.close();
        }
    }

