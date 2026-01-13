//Input: number: 1992    birthdate: 9
//Calculate super digit: append the date -> "19929" -> 1+9+9+2+9 = 30 -> 3+0 -> 3

package Basics.Strings;
import java.util.Scanner;

public class SuperDigit {
    public static int superDigit(String number){
        while(number.length() > 1) {  //loop until the no. has only 1 digit
            int sum = 0;
            for (char c : number.toCharArray()) {  //['1','9','9','2','9']
                sum = sum + c - '0';  //convert char to int and add
            }
            number = String.valueOf(sum);
        }
        return Integer.parseInt(number);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        String number = sc.nextLine();
        System.out.println("Enter the birth date: ");
        String birthdate = sc.nextLine();
        StringBuilder sb = new StringBuilder(number);
        sb.append(birthdate);
        int result = superDigit(sb.toString());
        System.out.println("Super digit: "+result);
    }
}








