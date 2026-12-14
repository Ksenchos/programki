package practice7.transport.model;

import java.util.Objects;

 public class Bicycle extends MovingObject {
    private String type;

    public Bicycle(String name, double distance, double time, String type, RoadType roadType, Route route) {
        super(name, distance, time, roadType, route);
        if (type == null || type.trim().isEmpty()) { throw new IllegalArgumentException("Тип велосипеда не может быть пустым"); }

        this.type = type;
    }

    public double calculateSpeed() {
        double baseSpeed = getDistance() / getTime();
        return Math.round((baseSpeed * getRoadType().getSpeedMultiplier()) * 100.0) / 100.0;
    }

    public String toString() {
        return super.toString() + ", Bicycle{type=" + type + "}";
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Bicycle bicycle = (Bicycle) o;
        return Objects.equals(type, bicycle.type);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), type);
    }
}
