package Basics.Besant;
    // Parent class
    class Bank {
        void interestRate() {
            System.out.println("Bank interest rate is 5%");
        }
    }
    // Child class
    class SBI extends Bank {
        void interestRate() {
            System.out.println("SBI interest rate is 6%");
        }
    }


