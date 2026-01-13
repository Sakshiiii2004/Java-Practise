package Basics.Besant;
    public class OverloadingExample {
        public static void main(String[] args) {
            Addition obj = new Addition();

            System.out.println("Sum of 2 numbers: " + obj.add(10, 20));
            System.out.println("Sum of 3 numbers: " + obj.add(10, 20, 30));
        }
    }

