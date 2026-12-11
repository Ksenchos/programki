import java.util.Objects;

class Car extends MovingObject {
    private String brand;
    private double fuelConsumption;

    public Car(String name, double distance, double time, String brand, double fuelConsumption) {
        super(name, distance, time);
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Марка автомобиля не может быть пустой");
        }
        if (fuelConsumption < 0) {
            throw new IllegalArgumentException("Расход топлива не может быть отрицательным");
        }

        this.brand = brand;
        this.fuelConsumption = fuelConsumption;
    }

    public double calculateSpeed() {
        double baseSpeed = super.calculateSpeed();
        return Math.round((baseSpeed * 1.05) * 100.0) / 100.0;
    }

    public String getInfo() {
        return super.getInfo() + ", Марка: " + brand + ", Расход топлива: " + fuelConsumption + "л/100км";
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Car car = (Car) o;
        return Double.compare(car.fuelConsumption, fuelConsumption) == 0 && Objects.equals(car.brand, brand);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), brand, fuelConsumption);
    }
}
