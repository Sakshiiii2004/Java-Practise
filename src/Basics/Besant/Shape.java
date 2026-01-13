package Basics.Besant;

    // Abstract class
    abstract class Shape {
        abstract void draw();   // abstract method

        void display() {        // normal method
            System.out.println("This is a shape");
        }
    }

    // Child class
    class Circle extends Shape {
        void draw() {
            System.out.println("Drawing a circle");
        }
    }




