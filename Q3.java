
class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle default constructor");
    }

    Vehicle(String number, String brand, double rent) {
        this.registrationNumber = number;
        this.brand = brand;
        this.rentPerDay = rent;
        System.out.println("Vehicle parameterized constructor");
    }

    Vehicle(Vehicle v) {
        this(v.registrationNumber, v.brand, v.rentPerDay);
        System.out.println("Vehicle copy constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean AC;

    Car() {
        super();
        System.out.println("Car default constructor");
    }

    Car(String number, String brand, double rent,
        int seats, boolean AC) {
        super(number, brand, rent);
        this.seats = seats;
        this.AC = AC;
        System.out.println("Car parameterized constructor");
    }

    Car(Car c) {
        super(c);
        this.seats = c.seats;
        this.AC = c.AC;
        System.out.println("Car copy constructor");
    }

    double calculateRent(int days) {
        double rent = rentPerDay * days;

        if (AC) {
            rent += rent * 0.10;
        }

        return rent;
    }

    void display() {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + AC);
        System.out.println("Rent: " + calculateRent(5));
    }
}

public class Q3 {
    public static void main(String[] args) {
        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        System.out.println("\nCopied Car:");
        Car c2 = new Car(c1);
        c2.display();

        System.out.println("\nPlaceholder:");
        Car c3 = new Car();
    }
}

/*
When a Car is created, Vehicle constructor runs first.
Reason: Java uses super() to initialize the parent class
before initializing the child class.
*/

