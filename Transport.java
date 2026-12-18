package methods;
abstract class Vehicle {
    abstract void move();
    void colour() {
        System.out.println("The vehicle moves from one place to another place");
    }
}
class Cycle extends Vehicle {
    void move() {
        System.out.println("Cycle moves");
    }
    void colour() {
        System.out.println("Cycle has two wheels");
    }
}
class Car extends Vehicle {
    void move() {
        System.out.println("Car moves");
    }
    void colour() {
        System.out.println("Car has four wheels");
    }
}
public class Transport {
    public static void main(String[] args) {
        Cycle c = new Cycle();
        c.move();
        c.colour();
        Car d = new Car();
        d.move();
        d.colour();
    }
}