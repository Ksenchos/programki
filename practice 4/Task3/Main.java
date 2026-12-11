import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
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
                    demonstrateOOP();
                    break;
                case 5:
                    System.out.println("Программа завершена");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Неверный пункт меню. Попробуйте снова.");
            }
        }
    }

    static void showMenu() {
        System.out.println("\nГлавное меню");
        System.out.println("1. Расчёт скорости");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Демонстрация ООП");
        System.out.println("5. Выход");
        System.out.print("Введите номер: ");
    }

    static int getValidMenuChoice() {
        while (true) {
            try {
                int choice = scanner.nextInt();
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
            double distance = getValidDouble("Введите расстояние в метрах: ", false);
            double time = getValidDouble("Введите время в секундах: ", true);

            try {
                if (type == 1) {
                    String brand = getValidString("Введите марку автомобиля: ");
                    double fuel = getValidDouble("Введите расход топлива (л/100км): ", false);
                    objects.add(new Car(name, distance, time, brand, fuel));
                } else if (type == 2) {
                    String bikeType = getValidString("Введите тип велосипеда: ");
                    objects.add(new Bicycle(name, distance, time, bikeType));
                } else {
                    System.out.println("Неверный тип объекта. Пропускаем.");
                    i--;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка при создании объекта: " + e.getMessage());
                i--;
            }
        }

        System.out.println("\nРезультаты расчёта");
        for (MovingObject obj : objects) {
            System.out.println(obj.getInfo());
            System.out.println("Скорость: " + obj.calculateSpeed() + " м/с\n");
        }
    }

    static void demonstrateOOP() {
        MovingObject someObject = new Car("Объект 1", 1500, 60, "Toyota", 8.5);
        System.out.println(someObject.getInfo());
        System.out.println("Скорость: " + someObject.calculateSpeed() + "м/с");

        Car car1 = new Car("Автомобиль 1", 5000, 120, "BMW", 10.0);
        Car car2 = new Car("Автомобиль 1", 5000, 120, "BMW", 10.0);
        Bicycle bike = new Bicycle("Велосипед 1", 2000, 300, "Горный");

        MovingObject[] objects = {car1, car2, bike};
        for (MovingObject obj: objects) {
            System.out.println(obj.getInfo());
            System.out.println("Скорость: " + obj.calculateSpeed() + "м/с\n");
        }

        System.out.println(car1);
        System.out.println(bike);
        System.out.println(car1.equals(car2));
        System.out.println(car1.equals(bike));
        System.out.println(car1.hashCode());
        System.out.println(car2.hashCode());
        System.out.println(bike.hashCode());

        try {
            Car badCar = new Car("", -100, 0, "Audi", 7.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании: " + e.getMessage());
        }
    }

    static void showProgramInfo() {
        System.out.println("\nО программе");
        System.out.println("Программа вычисляет скорость движения объекта");
        System.out.println("Формула: v = S / t");
        System.out.println("Версия: 4.0");
    }

    static void showDeveloperInfo() {
        System.out.println("\nО разработчике");
        System.out.println("ФИО: Яганова Ксения Владимировна");
        System.out.println("Группа: РИ-250931");
    }

    static int getValidObjectType() {
        while (true) {
            try {
                int type = scanner.nextInt();
                scanner.nextLine();
                if (type == 1 || type == 2) {
                    return type;
                } else {
                    System.out.print("Введите 1 (Автомобиль) или 2 (Велосипед): ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Ошибка! Введите 1 или 2: ");
                scanner.nextLine();
            }
        }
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

    static String getValidString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            } else {
                System.out.println("Ошибка! Значение не может быть пустым");
            }
        }
    }
}
