package Basics.Capgemini;

public class primeNumber {
    public static boolean prime() {
        int number = 6;
        int count = 0;
        boolean isprime = false;
        for(int i = 2; i < number; i++){
            if(number%i == 0){
                return false;
            }

        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(prime());
    }
}
