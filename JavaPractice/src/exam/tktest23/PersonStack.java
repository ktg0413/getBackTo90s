// you can add your package information here
package tktest23;
// Taegyun Kim
import java.util.EmptyStackException;

// complete the following PersonStack class
// the PersonStack class should have the class constructor, isEmpty(), push(), and pop() methods.
public class PersonStack {
    private final Person[] stack;
    private int top = -1;
    PersonStack() {
        stack = new Person[4];
    }
    // if we take the size
//    CoinStack(int size) {
//        stack = new Person=[size+1];
//    }

    public boolean isFull() {return top == stack.length - 1;}

    public boolean isEmpty() {
        return top == -1;
    }
    public void push(Person val) {
        if(!isFull()){ // check if it is full or not
            top++;
            stack[top] = val;
        } else {
            throw new EmptyStackException();
        }
    }

    // take out the value
    // because it returns Person,
    // you need to use pop().getName()
    // so that put out the string
    public Person pop() {
        if (!isEmpty()) {
            Person v = stack[top];
            stack[top] = null; // remove obj
            top--;
            return v;
        } else {
            throw new EmptyStackException();
        }
    }
}
