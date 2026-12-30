package MyQueue;

public class MyQueueTest {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        MyQueue q = new MyQueue(5);
        for(int i = 0; i < 5; i++) {
            if (q.enqueue(i)) {
                System.out.println("Success");
            } else {
                System.out.println("full");
                break;
            }
        }

        for(int i = 0; i < 5; i++) {
            int v = q.dequeue();
            if(v == -999999) {
                System.out.println("empty");
            } else {
                System.out.println(v);
            }
        }

    }
}