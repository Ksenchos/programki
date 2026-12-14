package practice7.transport.app;

import practice7.transport.exception.InvalidRouteException;
import practice7.transport.exception.InvalidVehicleStateException;
import practice7.transport.model.*;
import practice7.transport.exception.*;
import practice7.transport.model.*;
import practice7.transport.service.InputValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static InputValidator validator = new InputValidator(scanner);

    public static void main(String[] args) {
        boolean isRunning = true;

        while (isRunning) {
            showMenu();
            int choice = validator.getValidMenuChoice();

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
                    System.out.println("Неверный пункт меню. Попробуйте снова");
            }
        }
    }

    static void showMenu() {
        System.out.println("\nГлавное меню");
        System.out.println("1. Расчёт скорости");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Демонстрация исключений");
        System.out.println("5. Выход");
        System.out.print("Введите номер: ");
    }

    static void calculateSpeed() {
        System.out.println("\nРасчет скорости");
        System.out.println("Формула: Скорость = Расстояние / Время");

        System.out.print("Введите количество объектов: ");
        int count = validator.getValidPositiveInt();

        List<MovingObject> objects = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            System.out.println("\nОбъект " + (i + 1));
            System.out.print("Тип объекта (1 - Автомобиль, 2 - Велосипед): ");
            int type = validator.getValidObjectType();

            String name = validator.getValidString("Введите название: ");
            double distance = validator.getValidDouble("Введите расстояние (км, >= 0): ", false);
            double time = validator.getValidDouble("Введите время (ч, > 0): ", true);

            System.out.print("Тип дороги (1 - Трасса, 2 - Город, 3 - Бездорожье): ");
            RoadType roadType = validator.getValidRoadType();

            String startCity = validator.getValidString("Введите начальную точку маршрута: ");
            String endCity = validator.getValidString("Введите конечную точку маршрута: ");
            double routeDistance = validator.getValidDouble("Введите длину маршрута (км, > 0): ", true);

            try {
                validator.validateRoute(startCity, endCity, routeDistance);
                Route route = new Route(startCity, endCity, routeDistance);

                if (type == 1) {
                    String brand = validator.getValidString("Введите марку автомобиля: ");
                    double fuel = validator.getValidDouble("Введите расход топлива (л/100км, >= 0): ", false);
                    objects.add(new Car(name, distance, time, brand, fuel, roadType, route));
                } else if (type == 2) {
                    String bikeType = validator.getValidString("Введите тип велосипеда: ");
                    objects.add(new Bicycle(name, distance, time, bikeType, roadType, route));
                }
            } catch (InvalidRouteException e) {
                System.out.println("Ошибка маршрута: " + e.getMessage());
                i--;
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
        System.out.println("\nДемонстрация исключений\n");

        System.out.println("Стандартное исключение (IllegalArgumentException):");
        try {
            new Car("", 100, 5, "BMW", 8.0, RoadType.CITY, new Route("Москва", "Тверь", 170));
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано: " + e.getMessage());
        }

        System.out.println("\nПроверяемое исключение (InvalidRouteException):");
        try {
            validator.validateRoute("Москва", "Москва", 100);
        } catch (InvalidRouteException e) {
            System.out.println("Поймано: " + e.getMessage());
        }

        System.out.println("\nНепроверяемое исключение (InvalidVehicleStateException):");
        try {
            new Car("Монстр", 100, 5, "Monster", 150.0, RoadType.OFFROAD,
                    new Route("Москва", "Тверь", 170));
        } catch (InvalidVehicleStateException e) {
            System.out.println("Поймано: " + e.getMessage());
        }

        System.out.println("\nСтандартное исключение (InputMismatchException):");
        System.out.println("Введите букву вместо числа в меню");

        System.out.println("\nОбычный запуск (без ошибок)");
        MovingObject car = new Car("BMW X5", 500, 10, "BMW", 10.0, RoadType.HIGHWAY, new Route("Москва", "Тверь", 170));
        System.out.println(car.getInfo());
        System.out.println("Скорость: " + car.calculateSpeed() + " км/ч");
        System.out.println("Совет: " + car.getRoadAdvice());
        System.out.println("Маршрут: " + car.getRoute());
    }

    static void showProgramInfo() {
        System.out.println("\nО программе");
        System.out.println("Программа вычисляет скорость движения объекта");
        System.out.println("Формула: v = S / t");
        System.out.println("Версия: 7.0");
    }

    static void showDeveloperInfo() {
        System.out.println("\nО разработчике");
        System.out.println("ФИО: Яганова Ксения Владимировна");
        System.out.println("Группа: РИ-250931");
    }
}
