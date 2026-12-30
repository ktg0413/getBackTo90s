package interfaces;

// interface
interface RideAble {
    void rideOn();
}

class Bicycle implements RideAble {
    @Override
    public void rideOn() {
        System.out.println("Sit on the saddle");
    }
}

class Dinosaur implements RideAble {
    @Override
    public void rideOn() {
        System.out.println("Good luck!");
    }
}

// main
public class TestInterface {
    public static void main(String[] args) {
        System.out.println("Taegyun Kim");
        Bicycle bi = new Bicycle();
        bi.rideOn();

        Dinosaur di = new Dinosaur();
        di.rideOn();
    }
}
