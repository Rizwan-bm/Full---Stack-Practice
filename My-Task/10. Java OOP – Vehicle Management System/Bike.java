public class Bike extends Vehicle implements FuelEfficiency {
    private final double distanceKm;
    private final double fuelLiters;

    public Bike(String brand, double distanceKm, double fuelLiters) {
        super(brand);
        this.distanceKm = distanceKm;
        this.fuelLiters = fuelLiters;
    }

    @Override
    public void start() {
        System.out.println(brand + " bike engine started.");
    }

    @Override
    public void stop() {
        System.out.println(brand + " bike engine stopped.");
    }

    @Override
    public double calculateMileage() {
        if (fuelLiters <= 0) {
            return 0.0;
        }
        return distanceKm / fuelLiters;
    }
}