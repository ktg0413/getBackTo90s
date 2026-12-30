package jbquiztwo;

//Taegyun Kim
public class QuizMain {
    public static void main(String[] args) {
        System.out.println("Tagyun Kim");
        Pizza p = new Pizza("Margherita Pizza", 14.99, 12);
        Burger b = new Burger("Big Mac", 5.65, "special");

        System.out.println("Pizza info:");
        p.displayDetails();
        p.prepare();

        System.out.println("Burger info:");
        b.displayDetails();
        b.prepare();
    }
    
}
