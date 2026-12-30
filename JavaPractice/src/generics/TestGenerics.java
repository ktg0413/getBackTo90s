//Taegyun Kim
class GClass<T> {
    private T content;
    public GClass(T c) {
        content = c;
    }
    public T getContent() {
        return content;
    }
}
public class TestGenerics {
    public static void main(String[] args) {
        GClass<String> stringObject = new GClass<>("String object");
        GClass<Integer> intObject = new GClass<>(100);
        GClass<Double> doubleObject = new GClass<>(1.2);
        System.out.println("Get contents of the generic class: " + stringObject.getContent());
        System.out.println("Get contents of the generic class: " + intObject.getContent());
        System.out.println("Get contents of the generic class: " + doubleObject.getContent());
    }
}
