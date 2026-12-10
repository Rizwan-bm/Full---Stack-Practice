// Abstract class provides a common base for vehicles without forcing a single implementation
public abstract class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    // Subclasses must define how they start and stop
    public abstract void start();

    public abstract void stop();
}