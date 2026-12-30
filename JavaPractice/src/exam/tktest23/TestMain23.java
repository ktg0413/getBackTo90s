// you can add your package information here
package tktest23;
// Taegyun Kim

// do not modify the code below:
public class TestMain23 {
    public static void main(String[] args) {
        PersonStack ps = new PersonStack();
        ps.push(new Person("James"));
        ps.push(new Person("Jill"));
        ps.push(new Person("Felix"));
        ps.push(new Person("Simmons"));
        System.out.println("===== output =====");
        while (!ps.isEmpty()) {
            System.out.println(ps.pop().getName() + " ");
        }
    }
}
