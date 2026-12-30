/*
Taegyun Kim
9/14
 */

public class TestMain {
    public static void main(String[] args) {
        Vehicle c = new Car();
        Vehicle b = new Bicycle();

        System.out.println("Car");
        c.displayName();
        c.drive();

        System.out.println();

        System.out.println("Bicycle");
        b.displayName();
        b.drive();

        System.out.println();

        // Polymorphism using a Vehicle reference
        Vehicle v;

        v = b;
        v.displayName();
        v.drive();

        System.out.println();

        v = c;
        v.displayName();
        v.drive();
    }
}

abstract class Vehicle {
    abstract void displayName();
    abstract void drive();
}

class Car extends Vehicle {
    @Override
    void displayName() {
        System.out.println("This is a car");
    }

    @Override
    void drive() {
        System.out.println("I'm driving a car");
    }
}

class Bicycle extends Vehicle {
    @Override
    void displayName() {
        System.out.println("This is a bicycle");
    }

    @Override
    void drive() {
        System.out.println("I am riding a bicycle");
    }
}
