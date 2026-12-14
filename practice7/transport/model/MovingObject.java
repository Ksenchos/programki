package practice7.transport.model;

import java.util.Objects;

 public abstract class MovingObject implements Comparable<MovingObject> {
    private String name;
    private double distance;
    private double time;
    private RoadType roadType;
    private Route route;

    public MovingObject(String name, double distance, double time, RoadType roadType, Route route) {
        if (name == null || name.trim().isEmpty()) { throw new IllegalArgumentException("Название не может быть пустым"); }
        if (distance < 0) { throw new IllegalArgumentException("Расстояние не может быть отрицательным"); }
        if (time <= 0) { throw new IllegalArgumentException("Время должно быть больше нуля"); }
        if (roadType == null) { throw new IllegalArgumentException("Тип дороги не может быть null"); }
        if (route == null) { throw new IllegalArgumentException("Маршрут не может быть null"); }

        this.name = name;
        this.distance = distance;
        this.time = time;
        this.roadType = roadType;
        this.route = route;
    }

    public String getName() { return name; }
    public double getDistance() { return distance; }
    public double getTime() { return time; }
    public RoadType getRoadType() { return roadType; }
    public Route getRoute() { return route; }

    public abstract double calculateSpeed();

    public String getRoadAdvice() {
        return switch (roadType) {
            case HIGHWAY -> "Можете ехать быстро, но следите за камерами";
            case CITY -> "Соблюдайте скоростной режим, следите за пешеходами";
            case OFFROAD -> "Будьте осторожны, сбавьте скорость";
        };
    }

    public int compareTo(MovingObject other) {
        return Double.compare(other.calculateSpeed(), this.calculateSpeed());
    }

    public String getInfo() {
        return "Объект: " + name + ", Тип дороги: " + roadType.getDescription();
    }

    public String toString() {
        return "MovingObject{name=" + name + ", distance=" + distance + ", time=" + time + "}";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MovingObject that = (MovingObject) o;
        return Double.compare(that.distance, distance) == 0 && Double.compare(that.time, time) == 0 && Objects.equals(name, that.name) && roadType == that.roadType && Objects.equals(route, that.route);
    }

    public int hashCode() {
        return Objects.hash(name, distance, time);
    }
}
