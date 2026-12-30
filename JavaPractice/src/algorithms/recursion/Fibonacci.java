import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        Scanner num = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int no = num.nextInt();

        System.out.printf("%dth Fibonacci number is %d\n", no, fib(no));
        System.out.printf("%d! is %d\n", no, fact(no));
    }

    // calculate fibonacci number
    public static int fib(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return (fib(n-1) + fib(n-2));
        }
    }

    // calculate factorial
    public static int fact(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * fact(n-1);
        }
    }
}