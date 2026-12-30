package Stack;

public class Main {
    public static void main(String[] args) {
        MyStack st = new MyStack();

        for(int i = 0; i < 10; i++) {
            st.push(i);
        }
        while(!st.isEmpty()) {
            System.out.println(st.pop());
        }
    }
}
