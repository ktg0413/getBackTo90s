package jbtest12;
// modify the code below to use jbtest12.PromotionItem as its super class
// implement its constructor using the jbtest12.PromotionItem constructo
// and howItWorks() method to print "2 for the price of 1."

public class MultiBuys extends PromotionItem {
    MultiBuys(String n) {
        super(n);
    }
    @Override
    public void howItWorks() {
        System.out.print("2 for the price of 1.\n");
    }
}
