// you can add your package information here
package tktest22;
// Taegyun Kim

// complete the following List class with Generic type T
// the class should have the class constructor, getValue(), hasNext(), addNode(), getNextNode() methods.
public class List<T> {
    private T  val;
    private List next;

    List(T val) {
        this.val = val;
        next = null;
    }
    public T getValue() {
        return val;
    }
    public boolean hasNext() {
        return next != null;
    }
    public void addNode(List node) {
        List current = this;
        while(current.hasNext()) {
            current = current.next;
        }
        current.next = node;
    }
    public List getNextNode() {
        return next;
    }
}
