import java.util.ArrayList;
import java.util.Collections;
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
                    demonstrateSorting();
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
        System.out.println("4. Демонстрация сортировки");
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
            System.out.println("\n--- Объект " + (i + 1) + " ---");
            System.out.print("Тип объекта (1 - Автомобиль, 2 - Велосипед): ");
            int type = getValidObjectType();

            String name = getValidString("Введите название: ");
            double distance = getValidDouble("Введите расстояние (м, >= 0): ", false);
            double time = getValidDouble("Введите время (с, > 0): ", true);

            try {
                if (type == 1) {
                    String brand = getValidString("Введите марку автомобиля: ");
                    double fuel = getValidDouble("Введите расход топлива (л/100км, >= 0): ", false);
                    objects.add(new Car(name, distance, time, brand, fuel));
                } else if (type == 2) {
                    String bikeType = getValidString("Введите тип велосипеда: ");
                    objects.add(new Bicycle(name, distance, time, bikeType));
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка при создании объекта: " + e.getMessage());
                i--;
            }
        }

        System.out.println("\nРезультаты расчёта");
        for (MovingObject obj : objects) {
            System.out.println(obj.getInfo());
            System.out.println("Скорость: " + obj.calculateSpeed() + " м/с");
            System.out.println();
        }
    }

    static void demonstrateSorting() {
        List<MovingObject> objects = new ArrayList<>();

        objects.add(new Car("BMW X5", 5000, 120, "BMW", 10.0));
        objects.add(new Bicycle("Горный велосипед", 2000, 300, "Горный"));
        objects.add(new Car("Toyota Camry", 3000, 90, "Toyota", 8.5));
        objects.add(new Bicycle("Шоссейный велосипед", 5000, 600, "Шоссейный"));

        System.out.println("\nДо сортировки:");
        printObjects(objects);
        Collections.sort(objects);
        System.out.println("\nПосле сортировки:");
        printObjects(objects);

        System.out.println("\nПроверка equals() и hashCode()");
        Car car1 = new Car("BMW X5", 5000, 120, "BMW", 10.0);
        Car car2 = new Car("BMW X5", 5000, 120, "BMW", 10.0);
        Car car3 = new Car("Audi A4", 5000, 120, "Audi", 9.0);

        System.out.println("car1.equals(car2): " + car1.equals(car2));
        System.out.println("car1.equals(car3): " + car1.equals(car3));
        System.out.println("HashCode car1: " + car1.hashCode());
        System.out.println("HashCode car2: " + car2.hashCode());
        System.out.println("HashCode car3: " + car3.hashCode());

        System.out.println("\nПроверка параметров");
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

    static void showProgramInfo() {
        System.out.println("\nО программе");
        System.out.println("Программа вычисляет среднюю скорость движения объекта.");
        System.out.println("Формула: v = S / t");
        System.out.println("Версия: 5.0");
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
