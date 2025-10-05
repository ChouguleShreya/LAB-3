
abstract class Vehicle {
    String brand;
    int speed;
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
    abstract void start();
    void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }
}

interface FuelEfficient {
    double calculateMileage();
}

class Car extends Vehicle implements FuelEfficient {

    Car(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    void start() {
        System.out.println("Car Started...");
    }

    @Override
    public double calculateMileage() {
        return 18.0; 
    }
}

class Bike extends Vehicle implements FuelEfficient {
    Bike(String brand, int speed) {
        super(brand, speed);
    }
    @Override
    void start() {
        System.out.println("Bike Started...");
    }
    @Override
    public double calculateMileage() {
        return 40.0; 
    }
}

public class Lab3_VehicleSystem {
    public static void main(String[] args) {
        Vehicle car = new Car("Honda", 80);
        car.displayInfo();
        car.start();
        System.out.println("Mileage: " + ((FuelEfficient)car).calculateMileage() + " km/l");
        System.out.println();
        Vehicle bike = new Bike("Yamaha", 60);
        bike.displayInfo();
        bike.start();
        System.out.println("Mileage: " + ((FuelEfficient)bike).calculateMileage() + " km/l");
    }
}
