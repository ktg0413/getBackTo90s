package tkquizfive;

public class PersonList {
    private Person name; // using obj => when you need actually name, you need to write NameOfPersonList.getValue().getName();
    private PersonList next;

    public PersonList(Person name) {
        this.name = name;
        next = null;
    }

    public Person getValue() {
        return name; // return Person obj
    }

    public boolean hasNext() {
        return next != null;
    }

    public PersonList getNextNode() {
        return next;
    }

    public void addNode(PersonList node) {
        PersonList current = this;
        while(current.hasNext()){
            current = current.next;
        }
        current.next = node;
    }
}
