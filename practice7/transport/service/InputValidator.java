package practice7.transport.service;

import practice7.transport.exception.InvalidRouteException;
import practice7.transport.model.RoadType;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputValidator {
    private final Scanner scanner;

    public InputValidator(Scanner scanner) {
        this.scanner = scanner;
    }

    public int getValidMenuChoice() {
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
                System.out.println("Ошибка! Введите число от 1 до 5");
                scanner.nextLine();
            }
        }
    }

    public int getValidPositiveInt() {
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

    public int getValidObjectType() {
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

    public RoadType getValidRoadType() {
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

    public double getValidDouble(String prompt, boolean strictlyPositive) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                if (strictlyPositive && value <= 0) {
                    System.out.println("Ошибка! Число должно быть строго больше нуля");
                } else if (!strictlyPositive && value < 0) {
                    System.out.println("Ошибка! Число не может быть отрицательным");
                } else {
                    return value;
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите корректное число");
                scanner.nextLine();
            }
        }
    }

    public String getValidString(String prompt) {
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

    public void validateRoute(String startCity, String endCity, double distance) throws InvalidRouteException {
        if (startCity.equalsIgnoreCase(endCity)) {
            throw new InvalidRouteException("Начальная и конечная точки совпадают: " + startCity);
        }
        if (distance < 1) {
            throw new InvalidRouteException("Расстояние маршрута слишком маленькое: " + distance + " км");
        }
    }
}
