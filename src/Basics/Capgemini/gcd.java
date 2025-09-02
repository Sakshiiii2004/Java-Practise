package Basics.Capgemini;

public class gcd {
    public static void main(String[] args) {
        int num1 = 15;
        int num2 = 60;
        int n = 1;
        System.out.print("HCF of " + num1 + " and " + num2 + " is ");

            while (n != 0) {
                n = num1 % num2;
                if (n != 0) {
                    num1 = num2;
                    num2 = n;
                }
            }
            System.out.println(num2);


    }
}

