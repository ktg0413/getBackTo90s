package jbtest12;
// modify the code below to use jbtest12.PromotionItem as its super class
// implement its constructor using the jbtest12.PromotionItem constructor
// and howItWorks() method to print the message "buy one and get one free."

public class BOGO extends PromotionItem{
    BOGO(String n) {
        super(n);
    }

    @Override
    public void howItWorks() {
        System.out.print("buy one and get one free.\n");
    }
}
