package Basics.Besant;
    public class OverridingExample {
        public static void main(String[] args) {
            Bank b = new SBI();  // Parent reference, child object
            b.interestRate();
        }
    }
