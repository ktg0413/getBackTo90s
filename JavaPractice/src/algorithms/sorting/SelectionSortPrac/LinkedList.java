package SelectionSortPrac;

public class LinkedList {
    private long number; // value
    private LinkedList next; // next node

    // constructor
    public LinkedList(long num) {
        this.number = num;
        next = null;
    }
    // give number
    public long getValue() {
        return number;
    }
    // change value
    public void setValue(long num) {
        this.number = num;
    }
    public boolean hasNext() {return next != null;}
    public LinkedList getNext() {return next;}

    // adding new value
    public void addNode(LinkedList node) {
        LinkedList current = this;
        while(current.hasNext()){
            current = current.next;
        }
        current.next = node;
    }
}
