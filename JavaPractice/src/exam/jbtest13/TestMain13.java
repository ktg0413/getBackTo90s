package jbtest13;
// modify code below so that the program runs as shown in the example
// hint: you do not need to change the existing lines, 
//       but adding an exception handling codes for non-integer input. 
import java.util.Scanner;
import java.util.InputMismatchException;

class InvalidIntegerException extends RuntimeException {
    public InvalidIntegerException() {
        super("Error: the input need to be integer!");
    }
}

public class TestMain13 {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        Scanner kbd = new Scanner(System.in);
        int no = 7;
        int guess_no = 0;
        try {
            while (no != guess_no) {
                System.out.print("Enter a number: ");
                try {
                    guess_no = kbd.nextInt();
                } catch (InputMismatchException e) {
                    kbd.nextLine();
                    throw new InvalidIntegerException();
                }
                if (no > guess_no) {
                    System.out.printf("The number is higher than %d.\n", guess_no);
                } else {
                    System.out.printf("The number is lower than %d.\n", guess_no);
                }
            }
        } catch (InvalidIntegerException e) {
            System.err.println("Input Error: " + e.getMessage());
        }
        System.out.println("That is the number.");
        kbd.close();
    }
    
}
