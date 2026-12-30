/*
Aug 24
Taegyun Kim
 */
import java.util.Scanner;

public class CalculatingTotalInterest {
    public static void main(String[] args) {
        System.out.println("Tagyun Kim");
        CalculatingTotalInterest app = new CalculatingTotalInterest();
        Scanner input = new Scanner(System.in);
        System.out.printf("%.2f",app.getUserInput(input));
    }
    public double getUserInput(Scanner scanner) {
        System.out.println("Enter Annual Percentage Rate (APR): ");
        double apr = scanner.nextDouble();
        System.out.println("Enter number of years:");
        int years = scanner.nextInt();
        System.out.println("Enter principal amount:");
        double amount = scanner.nextDouble();
        System.out.printf("Total interest after %d years = $", years);
        return calculateTotalInterest(apr, years, amount);
    }

    public double calculateTotalInterest(double apr, int years, double amount) {
        return (apr * amount * years)/100.0;
    }
}
