public class Main {
    private static class Bike {
        private final String name;
        private final double speed;
        private final double fuelCapacity;

        Bike(String name, double speed, double fuelCapacity) {
            this.name = name;
            this.speed = speed;
            this.fuelCapacity = fuelCapacity;
        }

        void start() {
            System.out.println(name + " bike started at " + speed + " km/h.");
        }

        double calculateMileage() {
            return speed / fuelCapacity;
        }

        void stop() {
            System.out.println(name + " bike stopped.");
        }
    }

    public static void main(String[] args) {
        // Create and test a Car object
        Car car = new Car("Toyota", 300.0, 20.0);
        System.out.println("--- Car ---");
        car.start();
        System.out.printf("Mileage: %.2f km/l%n", car.calculateMileage());
        car.stop();

        System.out.println();

        // Create and test a Bike object
        Bike bike = new Bike("Honda", 220.0, 5.0);
        System.out.println("--- Bike ---");
        bike.start();
        System.out.printf("Mileage: %.2f km/l%n", bike.calculateMileage());
        bike.stop();
    }
}