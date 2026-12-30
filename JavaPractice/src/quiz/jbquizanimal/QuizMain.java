package jbquizanimal;

public class QuizMain {
    public static void main(String[] args) {
        Cat cat = new Cat("Milo");
        System.out.print("My name is ");
        cat.displayName();
        System.out.print("I'm a ");
        cat.displayType();

        Dog dog = new Dog("Buddy");
        System.out.print("My name is ");
        dog.displayName();
        System.out.print("I'm a ");
        dog.displayType();
    }
}


class Cat extends Animal {
    public Cat(String n) {
        super(n);
    }

    @Override
    public void displayName() {
        System.out.println(name);
    }

    @Override
    public void displayType() {
        System.out.println("Cat");
    }
}

class Dog extends Animal {
    public Dog(String n) {
        super(n);
    }

    @Override
    public void displayName() {
        System.out.println(name);
    }

    @Override
    public void displayType() {
        System.out.println("Dog");
    }
}