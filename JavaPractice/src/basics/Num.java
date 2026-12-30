/*
Aug 24
Taegyun Kim
 */

import java.util.Scanner;

public class Num {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        System.out.print("Enter a number: ");
        Num num = new Num();
        System.out.printf("The endtered number is %d.\n", num.getNumber());
    }

    public int getNumber() {
        Scanner input = new Scanner(System.in);
        return input.nextInt();
    }
}
