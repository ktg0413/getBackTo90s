package printwriter;
import java.io.File;
import java.io.PrintWriter;

public class TestMain {
    public static void main(String[] args) throws java.io.IOException {
        System.out.println("Taegyun Kim");
        String path = "C:\\Users\\kimte\\Downloads\\testfile4printwriter.txt";
        try {
            File f =new File(path);
            PrintWriter pw = new PrintWriter(f);
            pw.println("Hello Taegyun!");
            pw.println("This is ITEC 2150-04 class on T,Tr 18:30 - 20:30.");
            pw.println("It works");
            pw.close();
        } catch (java.io.FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
