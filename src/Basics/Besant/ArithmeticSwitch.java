package Basics.Besant;
import java.util.Scanner;
    public class ArithmeticSwitch {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            char choice;

            do {
                System.out.print("Enter first number: ");
                int num1 = sc.nextInt();

                System.out.print("Enter second number: ");
                int num2 = sc.nextInt();

                System.out.println("Choose an operation:");
                System.out.println("+  Addition");
                System.out.println("-  Subtraction");
                System.out.println("*  Multiplication");
                System.out.println("/  Division");

                char op = sc.next().charAt(0);

                switch (op) {
                    case '+':
                        System.out.println("Result = " + (num1 + num2));
                        break;

                    case '-':
                        System.out.println("Result = " + (num1 - num2));
                        break;

                    case '*':
                        System.out.println("Result = " + (num1 * num2));
                        break;

                    case '/':
                        if (num2 != 0)
                            System.out.println("Result = " + (num1 / num2));
                        else
                            System.out.println("Division by zero is not allowed.");
                        break;

                    default:
                        System.out.println("Invalid operation.");
                }

                System.out.print("Do you want to continue? (y/n): ");
                choice = sc.next().charAt(0);

            } while (choice == 'y' || choice == 'Y');

            System.out.println("Program stopped.");
            sc.close();
        }
    }
