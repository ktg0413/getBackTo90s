/*
Aug 24
Taegyun Kim
 */
import java.util.Scanner;

public class Sum2 {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        Sum2 s = new Sum2();
        Scanner n = new Scanner(System.in);
        int start = s.getNumberWithMessage("Enter a start number: ", n);
        int end = s.getNumberWithMessage("Enter an end number: ", n);
        System.out.printf("The sum of all numbers from %d to %d is %d!\n", start, end, s.getTotal(start, end));
    }

    public int getNumberWithMessage(String m, Scanner scanner) {
        System.out.print(m);
        return scanner.nextInt();
    }

    public int getTotal(int s, int e) {
        int sum = 0;
        for(int i = s; i <= e; i++) {
            sum += i;
        }
        return sum;
    }
}
