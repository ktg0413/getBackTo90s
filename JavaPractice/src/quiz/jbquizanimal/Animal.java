package jbquizanimal;

public abstract class Animal {
    String name;

    public Animal(String n) {
        name = n;
    }

    public void displayName() {
        System.out.println(name);
    }

    public abstract void displayType();
}