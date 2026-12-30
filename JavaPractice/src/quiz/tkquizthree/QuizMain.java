package tkquizthree;

// Taegyun Kim
class AnyThree<T> {
    private T first;
    private T second;
    private T third;

    public AnyThree(T first, T second, T third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public void printReverse() {
        System.out.printf(third + " ");
        System.out.printf(second +  " ");
        System.out.printf(first + "\n");
    }
}

public class QuizMain {
    public static void main(String[] args) {
        AnyThree<String> a1;
        AnyThree<Integer> a2;
        AnyThree<Double> a3;
        a1 = new AnyThree("one", "two", "three");
        a2 = new AnyThree(1, 2, 3);
        a3 = new AnyThree(1.1, 1.2, 1.3);

        a1.printReverse();
        a2.printReverse();
        a3.printReverse();

        System.out.println("Taegyun Kim");
    } 
}
