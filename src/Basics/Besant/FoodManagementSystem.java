package Basics.Besant;
    public class FoodManagementSystem {
        public static void main(String[] args) {
            // Vegetarian main course
            Vegetarian veg = new Vegetarian();
            veg.setDetails("Paneer Butter Masala", 150);
            veg.showType();
            veg.display();

            System.out.println();

            // Dessert
            Dessert sweet = new Dessert();
            sweet.setDetails("Gulab Jamun", 50);
            sweet.showType();
            sweet.display();
        }
}
