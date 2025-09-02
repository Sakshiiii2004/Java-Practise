package Basics;

public class FindLargest {
    public static void main(String[] args) {
        int a = 3; int b = 4; int c = 5;
        int largest;
        if(a >= b && a >= c){
            largest = a;
        } else if(b >= a && b >= c){
            largest = b;
        } else {
            largest = c;
        }
        System.out.println("The largest Number is: "+largest);
    }
}
