public class addTWoInt {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        addTWoInt ad = new addTWoInt();
        System.out.printf("5 + 7 = %d", ad.add(5, 7));
    }

    public int add (int x, int y) {
        return x + y;
    }
}

