package Basics;
import java.util.Scanner;
public class primeNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of I: ");
        int I = sc.nextInt();
        System.out.println("Prime No. from 1 to "+ I + " are: ");
        for(int i = 2; i <= I; i++){
            if(isPrime(i)){
                System.out.print(i+" ");
            }
        }
    }
    public static boolean isPrime(int num){
        if (num < 2)
            return false;
        for(int i = 2; i <= Math.sqrt(num); i++){
            if(num % i == 0)
                return false;
        }
        return true;
    }
}
