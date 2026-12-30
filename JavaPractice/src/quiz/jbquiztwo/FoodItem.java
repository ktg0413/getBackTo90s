package jbquiztwo;

//Taegyun Kim
public abstract class FoodItem {
    String name;
    double price;

    FoodItem(String n, double p) {
        name = n;
        price = p;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Price: $" + price);
    }

    // put your code here for the abstract method void prepare()
    public void prepare() {
        System.out.println("Name: " + name);
        System.out.println("Price: $" + price);
    }
}
