
package OOP;

class Vehicle {

    // Common responsibilities
    void start() {
        System.out.println("Vehicle is starting...");
    }

    void stop() {
        System.out.println("Vehicle is stopping...");
    }
}

class ElectricCar extends Vehicle {

    String location = "India";
    String power = "Electric Battery";

    void usePower() {
        System.out.println("EV uses " + power);
    }

    void showDetails() {
        System.out.println("Electric car details....");
        System.out.println("Location: " + location);
        System.out.println("Power: " + power);
    }
}

public class EVApp {

    public static void main(String[] args) {

        ElectricCar ev = new ElectricCar();

        ev.start();
        ev.usePower();
        ev.showDetails();
        ev.stop();
    }
}
