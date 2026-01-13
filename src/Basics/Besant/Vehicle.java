package Basics.Besant;

    // Interface
    interface Vehicle {
        void start();
    }

    // Class 1 implementing interface
    class Bike implements Vehicle {
        public void start() {
            System.out.println("Bike starts with kick");
        }
    }

    // Class 2 implementing interface
    class Car implements Vehicle {
        public void start() {
            System.out.println("Car starts with key");
        }
    }




