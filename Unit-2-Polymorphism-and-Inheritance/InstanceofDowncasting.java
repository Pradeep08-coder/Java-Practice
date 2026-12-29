class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    void playMusic() {
        System.out.println("Music system is on");
    }
}

public class InstanceofDowncasting {
    public static void main(String[] args) {
        Vehicle vehicle = new Car(); // upcasting

        if (vehicle instanceof Car) {
            Car car = (Car) vehicle; // downcasting
            car.start();
            car.playMusic();
        }
    }
}