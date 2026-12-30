package jbquiztwo;

//Taegyun Kim
// update the code below to use FoodItem class as its super class
public class Pizza extends FoodItem {
    int size;
    Pizza(String n, double p, int s) {
        super(n, p);
        size = s;
    }

    // put your code here for prepare() method.
    // The prepare() method should display "Preparing pizza with a size of " + size + " inches."
    // as shown in the example execution output
    @Override
    public void prepare() {
        System.out.println("Preparing pizza with a size of " + size + " inches.");
    }
}
