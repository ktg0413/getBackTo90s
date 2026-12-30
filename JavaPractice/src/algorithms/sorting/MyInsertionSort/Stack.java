package MyInsertionSort;

import java.util.ArrayList;
import java.util.EmptyStackException;

// Stack with array
public class Stack<T extends Comparable<T>> {
    private final ArrayList<T> stack = new ArrayList<>();
    private int top = -1;

    public boolean isEmpty() {
        return top == -1;
    }
    public int size() {
        return stack.size();
    }
    // add value
    public void push(T value) {
        top++;
        stack.add(value);
    }

    // take out the value
    public T pop() {
        if (!isEmpty()) {
            T v = stack.remove(top);
            top--;
            return v;
        } else {
            throw new EmptyStackException();
        }
    }

    public T peek() {
        if (!isEmpty()) {
            return stack.get(top);
        } else {
            throw new EmptyStackException();
        }
    }
}
