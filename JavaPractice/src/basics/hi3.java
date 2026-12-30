public class hi3 {
    public static void main(String[] args) {
        System.out.println("Taegyun kim");
        String message = "Hi";
        String name = "James";
        greetingWithMessageName(message, name);
    }
    static void greetingWithMessageName(String m, String n) {
        System.out.printf("%s %s!\n", m, n);
    }
}
