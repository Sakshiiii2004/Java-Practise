package Basics.Besant;
public class typeCastingExample {
        public static void main(String[] args) {
            // -------- Implicit Conversion
            int intValue = 50;
            double doubleValue = intValue;   // int → double (automatic)

            System.out.println("Implicit Conversion:");
            System.out.println("Int value: " + intValue);
            System.out.println("Double value: " + doubleValue);

            // -------- Explicit Conversion
            double price = 99.99;
            int roundedPrice = (int) price;  // double → int (manual cast)

            System.out.println("\nExplicit Conversion:");
            System.out.println("Double value: " + price);
            System.out.println("Int value after casting: " + roundedPrice);
        }
}
