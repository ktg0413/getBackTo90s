import java.io.File;
import java.util.Scanner;


public class TestScannerRead {
    public static void main(String[] args) throws java.io.IOException {
        String filePath = "C:\\Users\\kimte\\Downloads\\File Exception Handling in Java.txt";
        System.out.println("Taegyun Kim");
        try {
            File f =new File(filePath);
            Scanner sc = new Scanner(f);

            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        } catch (java.io.FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
