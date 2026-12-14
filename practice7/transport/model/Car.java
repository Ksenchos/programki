package practice7.transport.model;

import java.util.Objects;
import practice7.transport.exception.InvalidVehicleStateException;

public class Car extends MovingObject {
    private String brand;
    private double fuelConsumption;

    public Car(String name, double distance, double time, String brand, double fuelConsumption, RoadType roadType, Route route) {
        super(name, distance, time, roadType, route);
        if (brand == null || brand.trim().isEmpty()) { throw new IllegalArgumentException("Марка автомобиля не может быть пустой"); }
        if (fuelConsumption < 0) { throw new IllegalArgumentException("Расход топлива не может быть отрицательным"); }
        if (fuelConsumption > 100) { throw new InvalidVehicleStateException("Нереалистичный расход топлива: " + fuelConsumption + " л/100км"); }

        this.brand = brand;
        this.fuelConsumption = fuelConsumption;
    }

    public double calculateSpeed() {
        double baseSpeed = getDistance() / getTime();
        return Math.round((baseSpeed * getRoadType().getSpeedMultiplier() * 1.05) * 100.0) / 100.0;
    }

    public String toString() {
        return super.toString() + ", Car{brand=" + brand + ", fuelConsumption=" + fuelConsumption + "}";
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Car car = (Car) o;
        return Double.compare(car.fuelConsumption, fuelConsumption) == 0 && Objects.equals(brand, car.brand);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), brand, fuelConsumption);
    }
}
