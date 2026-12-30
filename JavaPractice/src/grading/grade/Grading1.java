/*
Aug 31
Taegyun Kim
 */
package grade;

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

        System.out.print("Please enter the faculty's first name: ");
        String fName = input.nextLine();
        System.out.print("Please enter the faculty's last name: ");
        String lName = input.nextLine();
        Faculty faculty = new Faculty(fName, lName);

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
        Student topStudent = students.get(hi);

        faculty.setTopStudent(topStudent);

        System.out.println(faculty);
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
class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Name: " + getName();
    }
}
class Faculty extends Person {
    private String firstName;
    private String lastName;
    private Student topStudent;

    public Faculty(String firstName, String lastName) {
        super(firstName + " " + lastName);
        this.firstName = firstName;
        this.lastName = lastName;
    }
    public void setTopStudent(Student topStudent) {
        this.topStudent = topStudent;
    }

    public Student getTopStudent() {
        return topStudent;
    }
    @Override
    public String toString() {
        String facultyName = firstName + " " + lastName;
        return "Faculty: " + facultyName +
                "\n"+ topStudent.getName() +
                " has the highest Score of " + topStudent.getScore() +
                "\nStudent Address: " + topStudent.getStreetAddress();
    }
    // firstName Getter & Setter
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
        setName(firstName + " " + this.lastName);
    }

    // lastName Getter & Setter
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
        setName(this.firstName + " " + lastName);
    }
}
class Student extends Person {
    private int score;
    private String streetAddress;

    public Student(String name, int score, String streetAddress){
        super(name);
        this.score = score;
        this.streetAddress = streetAddress;
    }

    @Override
    public String toString() {
        return "Name: " + getName() + ", Score: " + score + ", Address: " + streetAddress;
    }

    // score Getter & Setter
    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }
    // streetAddress Getter & Setter
    public String getStreetAddress() {
        return streetAddress;
    }
    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }
}
