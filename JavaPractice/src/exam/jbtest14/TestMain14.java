package jbtest14;
// modify code below so that the program runs as shown in the example
// hint: you may want to use System.out.printf method with "%-20s" format
//       to align the output as shown in the example output
//       also, consider to use while loop with the hasNext() method in Scanner
//       to check there are any remaining lines in the input casts.txt file.
import java.io.File;
import java.util.Scanner;

public class TestMain14 {
    public static void main(String[] args) {
        File castfile;
        File rolefile;
        Scanner cs;
        Scanner rs;

	// put your code here
        String castfilepath = "C:\\Users\\kimte\\Collage\\Itec 2150\\src\\jbtest14\\casts.txt";
        String rolefilepath = "C:\\Users\\kimte\\Collage\\Itec 2150\\src\\jbtest14\\roles.txt";

        System.out.println("Taegyun Kim");
        try {
            castfile =new File(castfilepath);
            cs = new Scanner(castfile);

            rolefile =new File(rolefilepath);
            rs = new Scanner(rolefile);
            System.out.printf("%-20s %s\n", "Cast", "Role");
            while (cs.hasNextLine() && rs.hasNextLine()) {
                String cast = cs.nextLine();
                String role = rs.nextLine();
                System.out.printf("%-20s %s\n", cast, role);
            }

        } catch (java.io.FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
