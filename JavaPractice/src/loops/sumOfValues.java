import java.util.Scanner;

public class sumOfValues {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        sumOfValues app = new sumOfValues();
        Scanner input = new Scanner(System.in);
        System.out.printf("%d",app.getUserInput(input));
    }

    public int getUserInput(Scanner scanner) {
        System.out.println("Enter the first number: ");
        int start = scanner.nextInt();
        System.out.println("Enter the second number: ");
        int end = scanner.nextInt();
        int sum = sumTwoIntegers(start, end);
        System.out.printf("Sum from %d to %d = ",start, end);
        return sum;
    }
    public int sumTwoIntegers(int start, int end) {
        int sum = 0;
        for(int i = start; i <=end; i++) {
            sum += i;
        }
        return sum;
    }
}
