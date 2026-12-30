package jbquiztwo;

//Taegyun Kim
// update the code below to use the FoodItem class as its super class.
public class Burger extends FoodItem {
    String type;

    Burger(String n, double p, String t) {
        super(n, p);
        type = t;
    }
    // put your code here for prepare() method.
    // The prepare() method should display "Preparing a " + type + " burger."
    // as shown in the example execution output
    @Override
    public void prepare() {
        System.out.println("Preparing a " + type + " burger.");
    }
}
