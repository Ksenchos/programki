// полный код со всеми классами

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Task {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean isRunning = true;

        while (isRunning) {
            showMenu();
            int choice = getValidMenuChoice();

            switch (choice) {
                case 1:
                    calculateSpeed();
                    break;
                case 2:
                    showProgramInfo();
                    break;
                case 3:
                    showDeveloperInfo();
                    break;
                case 4:
                    demonstrate();
                    break;
                case 5:
                    System.out.println("Программа завершена");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Неверный пункт меню. Попробуйте снова.");
            }
        }
        scanner.close();
    }

    static void showMenu() {
        System.out.println("\nГлавное меню");
        System.out.println("1. Расчёт скорости");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Демонстрация enum и record");
        System.out.println("5. Выход");
        System.out.print("Введите номер: ");
    }

    static int getValidMenuChoice() {
        while (true) {
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice >= 1 && choice <= 5) {
                    return choice;
                } else {
                    System.out.print("Введите число от 1 до 5: ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите число от 1 до 5: ");
                scanner.nextLine();
            }
        }
    }

    static void calculateSpeed() {
        System.out.println("\nРасчет скорости");
        System.out.println("Формула: Скорость = Расстояние / Время");

        System.out.print("Введите количество объектов: ");
        int count = getValidPositiveInt();

        List<MovingObject> objects = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            System.out.println("\nОбъект " + (i + 1));
            System.out.print("Тип объекта (1 - Автомобиль, 2 - Велосипед): ");
            int type = getValidObjectType();

            String name = getValidString("Введите название: ");
            double distance = getValidDouble("Введите расстояние (км, >= 0): ", false);
            double time = getValidDouble("Введите время (ч, > 0): ", true);

            System.out.print("Тип дороги (1 - Трасса, 2 - Город, 3 - Бездорожье): ");
            RoadType roadType = getValidRoadType();

            String startCity = getValidString("Введите начальную точку маршрута: ");
            String endCity = getValidString("Введите конечную точку маршрута: ");
            double routeDistance = getValidDouble("Введите длину маршрута (км, > 0): ", true);
            Route route = new Route(startCity, endCity, routeDistance);

            try {
                if (type == 1) {
                    String brand = getValidString("Введите марку автомобиля: ");
                    double fuel = getValidDouble("Введите расход топлива (л/100км, >= 0): ", false);
                    objects.add(new Car(name, distance, time, brand, fuel, roadType, route));
                } else if (type == 2) {
                    String bikeType = getValidString("Введите тип велосипеда: ");
                    objects.add(new Bicycle(name, distance, time, bikeType, roadType, route));
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка при создании объекта: " + e.getMessage());
                i--;
            }
        }

        System.out.println("\nРезультаты расчёта");
        for (MovingObject obj : objects) {
            System.out.println(obj.getInfo());
            System.out.println("Скорость: " + obj.calculateSpeed() + " км/ч");
            System.out.println("Совет: " + obj.getRoadAdvice());
            System.out.println("Маршрут: " + obj.getRoute());
            System.out.println();
        }
    }

    static void demonstrate() {
        MovingObject car1 = new Car("BMW X5", 500, 10, "BMW", 10.0, RoadType.HIGHWAY, new Route("Москва", "Тверь", 170));
        MovingObject bike1 = new Bicycle("Горный велосипед", 50, 5, "Горный", RoadType.OFFROAD, new Route("Парк Горького", "ВДНХ", 15));
        MovingObject car2 = new Car("Toyota Camry", 300, 15, "Toyota", 8.5, RoadType.CITY, new Route("Центр", "Спальный район", 25));
        MovingObject bike2 = new Bicycle("Шоссейный велосипед", 100, 4, "Шоссейный", RoadType.HIGHWAY, new Route("Москва", "Подольск", 40));

        List<MovingObject> vehicles = new ArrayList<>();
        vehicles.add(car1);
        vehicles.add(bike1);
        vehicles.add(car2);
        vehicles.add(bike2);

        System.out.println("\nДемонстрация enum и record");
        for (MovingObject v : vehicles) {
            System.out.println(v.getInfo());
            System.out.println("Скорость: " + v.calculateSpeed() + " км/ч");
            System.out.println("Совет: " + v.getRoadAdvice());
            System.out.println("Маршрут: " + v.getRoute() + "\n");
        }

        System.out.println("Сортировка транспорта по скорости");
        Collections.sort(vehicles);
        for (MovingObject v : vehicles) {
            System.out.println(v.getName() + ", Скорость: " + v.calculateSpeed() + " км/ч");
        }

        System.out.println("\nСортировка маршрутов по расстоянию");
        List<Route> routes = new ArrayList<>();
        routes.add(new Route("Москва", "Тверь", 170));
        routes.add(new Route("Парк Горького", "ВДНХ", 15));
        routes.add(new Route("Центр", "Спальный район", 25));
        routes.add(new Route("Москва", "Подольск", 40));

        System.out.println("До сортировки: " + routes);
        Collections.sort(routes);
        System.out.println("После сортировки: " + routes);
    }

    static void showProgramInfo() {
        System.out.println("\nО программе");
        System.out.println("Программа вычисляет скорость движения объекта");
        System.out.println("Формула: v = S / t");
        System.out.println("Версия: 6.0");
    }

    static void showDeveloperInfo() {
        System.out.println("\nО разработчике");
        System.out.println("ФИО: Яганова Ксения Владимировна");
        System.out.println("Группа: РИ-250931");
    }

    static double getValidDouble(String prompt, boolean strictlyPositive) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                if (strictlyPositive && value <= 0) {
                    System.out.println("Ошибка! Число должно быть строго больше нуля.");
                } else if (!strictlyPositive && value < 0) {
                    System.out.println("Ошибка! Число не может быть отрицательным.");
                } else {
                    return value;
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите корректное число.");
                scanner.nextLine();
            }
        }
    }

    static int getValidPositiveInt() {
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                if (value > 0) {
                    return value;
                } else {
                    System.out.print("Ошибка! Введите число больше нуля: ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите корректное число: ");
                scanner.nextLine();
            }
        }
    }

    static int getValidObjectType() {
        while (true) {
            try {
                int type = scanner.nextInt();
                scanner.nextLine();
                if (type == 1 || type == 2) {
                    return type;
                } else {
                    System.out.print("Ошибка! Введите 1 (Автомобиль) или 2 (Велосипед): ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите 1 или 2: ");
                scanner.nextLine();
            }
        }
    }

    static RoadType getValidRoadType() {
        while (true) {
            try {
                int type = scanner.nextInt();
                scanner.nextLine();
                if (type == 1) return RoadType.HIGHWAY;
                if (type == 2) return RoadType.CITY;
                if (type == 3) return RoadType.OFFROAD;
                System.out.print("Ошибка! Введите 1, 2 или 3: ");
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите 1, 2 или 3: ");
                scanner.nextLine();
            }
        }
    }

    static String getValidString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            } else {
                System.out.println("Ошибка! Значение не может быть пустым.");
            }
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
        return "MovingObject{name='" + name + "', distance=" + distance + ", time=" + time + "}";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MovingObject that = (MovingObject) o;
        return Double.compare(that.distance, distance) == 0 && Double.compare(that.time, time) == 0 && Objects.equals(name, that.name) && roadType == that.roadType && Objects.equals(route, that.route);
    }

    public int hashCode() {
        return Objects.hash(name, distance, time, roadType, route);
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
        return super.toString() + ", Car{brand='" + brand + "', fuelConsumption=" + fuelConsumption + "}";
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
        return super.toString() + ", Bicycle{type='" + type + "'}";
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
