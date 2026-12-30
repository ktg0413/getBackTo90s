package syquizone;

public class Ninja {
    String name;
    Ninja(String n) {
        name = n;
    }

    /*
    Every displayName function
    will act same in subclasses

    I didn't make this in subclass
    */
    void displayName() {
        System.out.println(name);
    }
}
