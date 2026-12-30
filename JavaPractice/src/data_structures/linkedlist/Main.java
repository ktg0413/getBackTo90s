package linkedlist;

public class Main {
    public static void main(String[] args) {
        LinkedList head = new LinkedList(2);
        LinkedList node1 = new LinkedList(1);
        LinkedList node2 = new LinkedList(5);
        LinkedList node3 = new LinkedList(0);

        head.addNode(node1);
        head.addNode(node2);
        head.addNode(node3);

        LinkedList current = head;
        while(current.hasNext()){
            System.out.println(current.getValue());
            current = current.getNext();
        }
        System.out.println(current.getValue());
    }
}
