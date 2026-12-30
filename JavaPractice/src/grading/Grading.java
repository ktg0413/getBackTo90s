/*
Aug 26
Taegyun Kim
 */

import java.util.Scanner;

public class Grading {
    public static void main(String[] args) {
        Avg avg = new Avg();
        System.out.println("Taegyun Kim");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student name: ");
        String name = sc.nextLine();
        avg.calculateGrade(sc);
        System.out.printf("Average: %.2f%n", avg.getAvg());
        System.out.printf("Highest Grade: %.2f%n", avg.getHighest());
        System.out.printf("Lowest Grade: %.2f%n",avg.getLowest());
        System.out.printf("Student: %s%n", name);
    }

}

class Avg {
    private int num; // numer of grades
    private double avg; // average grade
    private double highest; // highest grade
    private double lowest; // lowest grade
    private double[] arr;

    // Get grade info and make array
    // Not going to be used outside of class
    private void inputGrade(Scanner sc) {
        System.out.print("Enter number of grades: ");
        num = sc.nextInt();
        if (num <= 0) {
            // todo!
            // when user's input is 0 or less.
        }
        arr = new double[num];
        for(int i = 0; i < num; i++) {
            System.out.printf("Enter grade %d: ",i+1);
            arr[i]= sc.nextDouble();
        }
        // assign value
        highest = arr[0];
        lowest = arr[0];
        avg = 0;
    }
    private void highestGrade() {
        for(int i = 1; i < num; i++) {
            if(arr[i] > highest) {
                highest = arr[i];
            }
        }
    }
    private void lowestGrade() {
        for(int i = 1; i < num; i++) {
            if(arr[i] < lowest) {
                lowest = arr[i];
            }
        }
    }

    // entry of this class
    public void calculateGrade(Scanner sc) {
        System.out.println("Input your answer following these questions");
        inputGrade(sc);
        highestGrade();
        lowestGrade();
        System.out.println("Starting calculation");
        for(int i = 0; i < num; i++) {
            avg += arr[i];
        }
        avg /= num;
    }

    //public int getNum() {return num;}
    //public void setNum(int num) {this.num = num;}
    public double getAvg() {return avg;}
    //public void setAvg(double avg) {this.avg = avg;}
    public double getHighest() {return highest;}
    //public void setHighest(double highest) {this.highest = highest;}
    public double getLowest() {return lowest;}
    //public void setLowest(double lowest) {this.lowest = lowest;}
}
