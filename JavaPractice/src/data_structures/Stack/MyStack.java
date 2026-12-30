package Stack;

import java.util.EmptyStackException;

//Taegyun Kim
public class MyStack {
    private final int [] stack = new int[100];
    private int tops = -1;

    public boolean isEmpty() {return tops == -1;}
    public boolean isFull() {return tops == 99;}

    public int size() {return stack.length;}

    public void push(int v) {
        if(!isFull()) {
            tops++;
            stack[tops] = v;
        } else {
            throw new StackOverflowError("Stack overflow");
        }
    }

    public int pop() {
        if(!isEmpty()) {
            int v = stack[tops];
            tops--;
            return v;
        } else {
            throw new EmptyStackException();
        }
    }
}
