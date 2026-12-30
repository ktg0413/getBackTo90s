package MyInsertionSort;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        // random number gen
        // seed using time
        long seed = System.currentTimeMillis();
        Random rand = new Random(seed);

        Stack<Long> st = new Stack<Long>();

        // put random values
        for(int i = 0; i < 100; i++) {
            st.push(rand.nextLong());
        }
        Stack<Long> l = insertionSort(st);
        for(int i = 0; i < 100; i++) {
            System.out.println(l.pop());
        }
    }

    // sorting
    // first time, the tmep is empty, so there isn't previous
    // so it will pass the second while and put the first one(the top)
    // into temp.

    // exp) [4, 3, 5]
    // pop order -> 5,3,4
    // put 5 to temp [5]
    // take out the 3 -> compare
    // 5 > 3 -> put 5 into original stack and put the 3 into temp [3]
    // put 5(top of original) to temp [3, 5]
    // take out 4 -> compare
    // 5 > 4 -> put 5 into original stack and put the 4 into temp [3, 4]
    // put 5 to temp [3, 4, 5]
    // the original is empty -> outter loop will end.

    public static <T extends Comparable<T>> Stack<T> insertionSort(Stack<T> st){
        Stack<T> temp = new Stack<T>(); // temp stack
        // first time, the tmep is empty, so there isn't previous
        // so it will pass the second while and put the first one(the top) into temp.

        // until array stack is empty
        while (!st.isEmpty()){
            T current = st.pop(); // take out the value from top
            while(!temp.isEmpty() && temp.peek().compareTo(current) > 0) {
                // if the previous one is bigger than current
                st.push(temp.pop()); // put the current one to st
            }
            temp.push(current); // put the current one to temp.
        }
        // It's actually reversed because we can only put out top [3, 4, 5]
        // pop order -> 5 -> 4 -> 3
        // I want to put largest to bottom so that show smallest to largest
        // 3 -> 4 -> 5
        // So reversing the stack
        while(!temp.isEmpty()){
            st.push(temp.pop());
        }
        return st;
    }
}
