import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Task {
    public static void main(String[] args) {
        MovingObject car1 = new Car("BMW X5", 500, 10, "BMW", 10.0, RoadType.HIGHWAY, new Route("Москва", "Тверь", 170));
        MovingObject bike1 = new Bicycle("Горный велосипед", 50, 5, "Горный", RoadType.OFFROAD, new Route("Парк Горького", "ВДНХ", 15));
        MovingObject car2 = new Car("Toyota Camry", 300, 15, "Toyota", 8.5, RoadType.CITY, new Route("Центр", "Спальный район", 25));
        MovingObject bike2 = new Bicycle("Шоссейный велосипед", 100, 4, "Шоссейный", RoadType.HIGHWAY, new Route("Москва", "Подольск", 40));

        List<MovingObject> vehicles = new ArrayList<>();
        vehicles.add(car1);
        vehicles.add(bike1);
        vehicles.add(car2);
        vehicles.add(bike2);

        for (MovingObject v: vehicles) {
            System.out.println(v.getInfo());
            System.out.println("Скорость: " + v.calculateSpeed() + " м/с");
            System.out.println("Совет: " + v.getRoadAdvice());
            System.out.println("Маршрут: " + v.getRoute() + "\n");
        }

        Collections.sort(vehicles);
        for (MovingObject v: vehicles) {
            System.out.println(v.getName() + " , Скорость: " + v.calculateSpeed() + "м/с");
        }

        List<Route> routes = new ArrayList<>();
        routes.add(new Route("Москва", "Тверь", 170));
        routes.add(new Route("Парк Горького", "ВДНХ", 15));
        routes.add(new Route("Центр", "Спальный район", 25));
        routes.add(new Route("Москва", "Подольск", 40));

        System.out.println("\nДо сортировки: " + routes);
        Collections.sort(routes);
        System.out.println("После сортировки: " + routes);
    }
}


enum RoadType {
    HIGHWAY("Трасса", 1.2),
    CITY("Город", 0.8),
    OFFROAD("Бездорожье", 0.5);

    private final String description;
    private final double speedMultiplier;

    RoadType(String description, double speedMultiplier) {
        this.description = description;
        this.speedMultiplier = speedMultiplier;
    }

    public String getDescription() { return description; }
    public double getSpeedMultiplier() { return speedMultiplier; }
}


record Route(String startCity, String endCity, double distance) implements Comparable<Route> {
    public int compareTo(Route other) {
        return Double.compare(this.distance, other.distance);
    }

    public String toString() {
        return startCity + ", " + endCity + " (" + distance + " км)";
    }
}


abstract class MovingObject implements Comparable<MovingObject> {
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


class Car extends MovingObject {
    private String brand;
    private double fuelConsumption;

    public Car(String name, double distance, double time, String brand, double fuelConsumption, RoadType roadType, Route route) {
        super(name, distance, time, roadType, route);
        if (brand == null || brand.trim().isEmpty()) { throw new IllegalArgumentException("Марка автомобиля не может быть пустой"); }
        if (fuelConsumption < 0) { throw new IllegalArgumentException("Расход топлива не может быть отрицательным"); }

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

class Bicycle extends MovingObject {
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
