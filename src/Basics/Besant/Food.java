package Basics.Besant;
 public class Food {
    String name;
    double price;

    void setDetails(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Food Name: " + name);
        System.out.println("Price: $" + price);
    }
}
class Vegetarian extends Food {
    void showType() {
        System.out.println("Type: Vegetarian");
    }
}

class Dessert extends Food {
    void showType() {
        System.out.println("Type: Dessert");
    }
}






