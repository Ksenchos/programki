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
        double baseSpeed = getDistance() / getTime();
        double efficiencyCoefficient = 1.05;
        return Math.round((baseSpeed * efficiencyCoefficient) * 100.0) / 100.0;
    }

    public String getInfo() {
        return super.getInfo() + ", Марка: " + brand + ", Расход: " + fuelConsumption + " л/100км";
    }

    public String toString() {
        return super.toString() + ", Car{brand='" + brand + "', fuelConsumption=" + fuelConsumption + "}";
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Double.compare(car.fuelConsumption, fuelConsumption) == 0 && Objects.equals(brand, car.brand);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), brand, fuelConsumption);
    }
}
