package Basics.Capgemini;

public class fibonacci {
    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        int nextTerm = 0;
        int n = 15;
        System.out.print(a+" "+b+" ");
        for(int i=2; i<n; i++){
            nextTerm = a+b;
            a = b;
            b = nextTerm;
            System.out.print(nextTerm+" ");
        }
    }
}
