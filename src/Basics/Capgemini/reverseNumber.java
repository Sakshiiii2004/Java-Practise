package Basics.Capgemini;

public class reverseNumber {
    public static void main(String[] args) {
        int number = 12345;
        String numStr = Integer.toString(number);
        String reversedStr = new StringBuilder(numStr).reverse().toString();
        int reversedNum = Integer.parseInt(reversedStr);
        System.out.println("Original Number: "+number);
        System.out.println("Reversed Number: "+reversedNum);
    }
}
