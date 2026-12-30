package jbtest12;

public class TestMain12 {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        BOGO milk = new BOGO("Horizon milk");
        MultiBuys chips = new MultiBuys("Pringles");

        PromotionItem pi = milk;
        System.out.print(pi.getName() + " is on sale as ");
        pi.howItWorks();

        pi = chips;
        System.out.print(pi.getName() + " is on sale as ");
        pi.howItWorks();
    }
}
