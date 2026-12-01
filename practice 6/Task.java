import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Task {
    public static void main(String[] args) {
        List<MovingObject> objects = new ArrayList<>();

        objects.add(new Car("BMW X5", 5000, 120, "BMW", 10.0));
        objects.add(new Bicycle("Горный велосипед", 2000, 300, "Горный"));
        objects.add(new Car("Toyota Camry", 3000, 90, "Toyota", 8.5));
        objects.add(new Bicycle("Шоссейный велосипед", 5000, 600, "Шоссейный"));

        printObjects(objects);
        Collections.sort(objects);
        printObjects(objects);

        Car car1 = new Car("BMW X5", 5000, 120, "BMW", 10.0);
        Car car2 = new Car("BMW X5", 5000, 120, "BMW", 10.0);
        Car car3 = new Car("Audi A4", 5000, 120, "Audi", 9.0);

        System.out.println(car1.equals(car2));
        System.out.println(car1.equals(car3));
        System.out.println(car1.hashCode());
        System.out.println(car2.hashCode());
        System.out.println(car3.hashCode());

        try {
            Car badCar = new Car("", -100, 0, "Audi", 7.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании: " + e.getMessage());
        }
    }


    private static void printObjects(List<MovingObject> list) {
        for (MovingObject obj : list) {
            System.out.println(obj);
            System.out.println("Скорость: " + obj.calculateSpeed() + " м/с\n");
        }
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
    private String roadType;
    private Route route;

    public MovingObject(String name, double distance, double time) {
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

    public double getDistance() { return distance; }
    public double getTime() { return time; }

    public abstract double calculateSpeed();

    public int compareTo(MovingObject other) {
        return Double.compare(other.calculateSpeed(), this.calculateSpeed());
    }

    public String getInfo() {
        return "Объект: " + name + ", Расстояние: " + distance + " м, Время: " + time + " с";
    }

    public String toString() {
        return "MovingObject{name=" + name + ", distance=" + distance + ", time=" + time + "}";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MovingObject that = (MovingObject) o;
        return Double.compare(that.distance, distance) == 0 && Double.compare(that.time, time) == 0 && Objects.equals(name, that.name);
    }

    public int hashCode() {
        return Objects.hash(name, distance, time);
    }
}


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

class Bicycle extends MovingObject {
    private String type;

    public Bicycle(String name, double distance, double time, String type) {
        super(name, distance, time);
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Тип велосипеда не может быть пустым");
        }

        this.type = type;
    }

    public double calculateSpeed() {
        double baseSpeed = getDistance() / getTime();
        double efficiencyCoefficient = 1.0;
        return Math.round((baseSpeed * efficiencyCoefficient) * 100.0) / 100.0;
    }

    public String getInfo() {
        return super.getInfo() + ", Тип велосипеда: " + type;
    }

    public String toString() {
        return super.toString() + ", Bicycle{type=" + type + "}";
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Bicycle bicycle = (Bicycle) o;
        return Objects.equals(type, bicycle.type);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), type);
    }
}
