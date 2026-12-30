// Err
class ArithmeticException extends RuntimeException {
    public ArithmeticException() {
        super("Error: the divisor cannot be zero!");
    }
}

// Exception div
class Div {
    public int divideWithException(int no1, int no2){
        if(no2 == 0) {
            throw new ArithmeticException();
        }
        return (no1/no2);
    }
}

// main
public class QuotientExceptionHandling {
    public static void main(String[] args) {
        System.out.println("Teagyun Kim");
        Div d = new Div();

        int num1 = 5; // numerator
        int num2 = 0; // denominator

        try {
            int result = d.divideWithException(num1,num2);
            System.out.printf("%d / %d = %d", num1, num2, result);
        } catch (ArithmeticException e) {
            System.err.println("Division Error: " + e.getMessage());
        }
    }
}
