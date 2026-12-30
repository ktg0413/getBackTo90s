// you can add your package information here
package tktest23;
// I guess isGreaterThan is for the sorting. didn't use here.
// Taegyun Kim

// do not modify the code below:
public class Person {
    private String name;
    Person(String n) {
        name = n;
    }
    public String getName() {
        return name;
    }
    public boolean isGreaterThan(Person p) {
        if (name.compareTo(p.getName()) > 0) {
            return true;
        } else {
            return false;
        }
    }
}
