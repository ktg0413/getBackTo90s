/*
Aug 24
Taegyun Kim
 */
import javax.swing.*;
import java.util.Scanner;

public class AverageCalculator {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        Average avg = new Average();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.printf("Average: %.1f%n", avg.calculateAverage(input));
        System.out.printf("Student: %s", name);
    }
}

class Average {
    public double[] inputGrade(Scanner in) {
        System.out.print("Enter number of grades: ");
        int num = in.nextInt();
        double[] arr = new double[num];
        for(int i = 0; i < num; i++) {
            System.out.printf("Enter grade %d: ", i+1);
            arr[i]=in.nextDouble();
        }
        return arr;
    }

    public double calculateGrade(Scanner in) {
        double[] arr = inputGrade(in);
        int len = arr.length;
        double sum = 0;
        for(int i = 0; i < len; i++){
            sum += arr[i];
        }
        return sum/len;
    }

    public double calculateAverage(Scanner in) {
        return calculateGrade(in);
    }
}
