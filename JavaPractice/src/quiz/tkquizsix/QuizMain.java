package tkquizsix;

public class QuizMain {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        CoinStack st = new CoinStack();
        st.push(new Coin("penny"));
        st.push(new Coin("nickel"));
        st.push(new Coin("dime"));
        st.push(new Coin("quarter"));
        while (!st.isEmpty()) {
            // because of this I will put coin obj in the list
            System.out.println(st.pop().getCoinName());
        }
    }
}
