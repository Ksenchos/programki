import java.util.Objects;

public class Main {
    public static void main(String[] args) {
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
}
