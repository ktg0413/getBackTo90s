import java.util.Scanner;

public class StringRev {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        Scanner n = new Scanner(System.in);
        System.out.print("Enter any words: ");
        String s = n.nextLine();
        System.out.printf("%s",reverse(s));
    }

    public static String reverse(String s) {
        if (s.length() <= 1) {
            return s;
        }
        return reverse(s.substring(1)) + s.charAt(0);
    }
}
