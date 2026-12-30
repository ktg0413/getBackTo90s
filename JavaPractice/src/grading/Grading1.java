/*
Aug 31
Taegyun Kim
 */

import java.util.Scanner;
import java.util.ArrayList;

public class Grading1 {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        // init
        ArrayList<Student> students = new ArrayList<>();
        Grading1 ap = new Grading1();

        // Scanner setting
        Scanner input = new Scanner(System.in);
        System.out.print("How many students are in the class: ");
        int num = input.nextInt();
        input.nextLine(); // remove \n after nextInt()

        // Take the input
        for(int i = 0; i < num; i++) {
            System.out.print("Please enter the student's name: ");
            String name = input.nextLine();

            System.out.print("Please enter the student's score: ");
            int score = input.nextInt();
            input.nextLine(); // remove \n after nextInt()

            System.out.print("Please enter the student's street address: ");
            String streetAddress = input.nextLine();

            students.add(new Student(name, score, streetAddress));
        }

        // Calculate highest value once
        int hi = ap.highest(students);
        System.out.printf("%s has the highest score of %d%n", students.get(hi).getName(), students.get(hi).getScore());
        System.out.printf("Street Address: %s", students.get(hi).getStreetAddress());
    }

    // If I use index instead of real value, I can access to the name list too.
    // I know it could be more complex, it is more efficient.
    int highest(ArrayList<Student> list){

        int max = 0;
        for(int i = 1; i < list.size(); i++){
            if(list.get(i).getScore() > list.get(max).getScore()) {
                max = i;
            }
        }
        return max;
    }
}

class Student {
    private String name;
    private int score;
    private String streetAddress;

    public Student(String name, int score, String streetAddress){
        this.name = name;
        this.score = score;
        this.streetAddress = streetAddress;
    }

    public String getName() {return name;}
    public int getScore() {return score;}
    public String getStreetAddress() {return streetAddress;}

//    public void setName(String name) {this.name = name;}
//    public void setScore(int score) {this.score = score;}
//    public void setStreetAddress(String streetAddress) {this.streetAddress = streetAddress;}
}
