/*
Aug 24
Taegyun Kim
 */

public class Sum {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        Sum n = new Sum();
        System.out.printf("The sum of all numbers from 1 to 20 is %d", n.total());
    }

    public int total() {
        int sum = 0;
        for(int i = 1; i <= 20; i++) {
            sum += i;
        }
        return sum;
    }
}
