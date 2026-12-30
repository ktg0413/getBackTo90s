package jbquizvehicle;

public class QuizeMain {
    public static void main(String[] args) {
        Car car = new Car("Toyota");
        car.displayName();
        car.displayType();

        Motorcycle motor = new Motorcycle("Honda");
        motor.displayName();
        motor.displayType();
    }
}

class Car extends Vehicle {
    public Car(String b) {
        super(b);
    }

    @Override
    public void displayName() {
        System.out.println(brand);
    }

    void displayType() {
        System.out.println("I'm a Car");
    }
}

class Motorcycle extends Vehicle {
    public Motorcycle(String b) {
        super(b);
    }

    @Override
    public void displayName() {
        System.out.println(brand);
    }

    void displayType() {
        System.out.println("I'm a Motorcycle");
    }
}
