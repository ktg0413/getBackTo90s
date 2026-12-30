package linkedlist;

public class LinkedList {
    private int number;
    private LinkedList next;

    public LinkedList(int num) {
        this.number = num;
        next = null;
    }

    public int getValue() {
        return number;
    }

    public boolean hasNext() {
        return next != null;
    }

    public LinkedList getNext() {
        return next;
    }

    public void addNode(LinkedList node) {
        LinkedList current = this;
        while(current.hasNext()){
            current = current.next;
        }
        current.next = node;
    }
}
