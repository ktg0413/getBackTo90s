
class InvalidScoreException extends RuntimeException {
    public InvalidScoreException(int score) {
        super("Score must be between 0 and 100. Provided score: " + score);
    }
}

class GradeBook {

    public void recordScore(int score) {
        if (score < 0 || score > 100) {
            throw new InvalidScoreException(score);
        }

        System.out.println("Score recorded: " + score);
    }
}

public class Main {
    public static void main(String[] args) {
        GradeBook book = new GradeBook();

        try {
            book.recordScore(105);
        } catch (InvalidScoreException e) {
            System.err.println("Validation Error: " + e.getMessage());
        }
    }
}
