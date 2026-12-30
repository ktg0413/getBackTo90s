package MyQueue;

public class MyQueue {
    private int front, back, size;
    private int [] data;

    public MyQueue(int size) {
        this.size = size+1;
        front = 0;
        back = 0;
        data = new int[size];
    }

    public boolean isFull() {
        return front == ((back + 1) % size);
    }

    public boolean isEmpty() {
        return front == back;
    }

    public boolean enqueue(int v) {
        if(!isFull()) {
            data[back] = v;
            back = (back + 1) % size;
            return true;
        } else {
            return false;
        }
    }

    public int dequeue() {
        if(!isEmpty()) {
            int v = data[front];
            front = (front + 1) % size;
            return v;
        } else {
            return -999999;
        }
    }
}
