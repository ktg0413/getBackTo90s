/*
Taegyun Kim
9/16 quiz 1
 */
package syquizone;

public class QuizMain {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        UzumakiClan naruto = new UzumakiClan("Naruto Uzumaki");
        System.out.print("My name is ");
        naruto.displayName();
        System.out.print("I'm in ");
        naruto.displayClan();

        UchihaClan sasuke = new UchihaClan("Sasuke Uchiha");
        System.out.print("My name is ");
        sasuke.displayName();
        System.out.print("I'm in ");
        sasuke.displayClan();
    }
}

