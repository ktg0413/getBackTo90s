import java.util.Scanner;

public class TestRecursion {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        Scanner kbd = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int no = kbd.nextInt();
        TestRecursion obj = new TestRecursion();
        System.out.printf("%d factorial is %d\n", no, obj.fact(no));
    }

    public int fact(int n) {
        if (n >0) {
            return (n * fact(n-1));
        } else {
            return 1;
        }
    }
}
