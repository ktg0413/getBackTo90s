package tkquizfour;
// Taegyun Kim
import java.util.Arrays;

class QuizMain {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        String[] strArray = {"one", "two", "three"};
        printReverseOrder(strArray);
    }
    public static void printReverseOrder(String[] ary) {
        // complete here to print the array element in reverse order
        // *** This printReverseOrder() MUST use recursion to print in reverse order ***
        // hint use Arrays.copyOfRange() to make a smaller array
        if(ary.length > 1) {
            System.out.println(ary[ary.length-1]);
            String[] split = Arrays.copyOfRange(ary, 0, ary.length - 1);
            printReverseOrder(split);
        } else {
            System.out.println(ary[0]);
        }
    }
}
