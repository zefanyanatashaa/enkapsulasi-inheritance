package inheritance;

//Vehicle
class Vehicle {
    String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    void start() {
        System.out.println("Vehicle starts");
    }
}

//Car
class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + " car starts with a key");
    }
}

//Motorcycle
class Motorcycle extends Vehicle {
    public Motorcycle(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + " motorcycle starts with a button");
    }
}

//Main
public class Latihan1 {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car("Toyota"),
            new Motorcycle("Yamaha"),
            new Car("Honda")
        };

        for (Vehicle v : vehicles) {
            v.start();  // Polymorphism in action
        }
    }
}

