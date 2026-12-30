package tkquizsix;

import java.util.EmptyStackException;

public class CoinStack {
    // I used list instead of arraylist because you required me to make isFull() function
    private final Coin[] stack;
    private int top = -1;

    // constructor
    CoinStack() {
        stack = new Coin[4];
    }
    // if we take the size
//    CoinStack(int size) {
//        stack = new String[size+1];
//    }

    // check condition
    public boolean isEmpty() {
        return top == -1;
    }
    public boolean isFull() {return top == stack.length - 1;}

    // add value
    public void push(Coin value) {
        if(!isFull()){ // check if it is full or not
            top++;
            stack[top] = value;
        } else {
            throw new EmptyStackException();
        }
    }
    // take out the value
    // because it return Coin,
    // you need to use pop().getCoinName()
    // so that put out the string
    public Coin pop() {
        if (!isEmpty()) {
            Coin v = stack[top];
            stack[top] = null; // remove obj
            top--;
            return v;
        } else {
            throw new EmptyStackException();
        }
    }

}
