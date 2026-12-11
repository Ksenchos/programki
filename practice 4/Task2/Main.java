import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        Developer dev = new Developer("Иванов Иван Иванович", 150000, 2020, "Высшее", "Java");
        Teacher teach = new Teacher("Петров Петр Петрович", 80000, 2015, "Высшее", "Программирование");
        Manager men = new Manager("Пупкин Василий Александрович", 100000, 2018, "MBA", "Отдел продаж");

        Employer[] staff = {dev, teach, men};

        System.out.println("Полиморфизм:");
        for (Employer employee: staff) {
            System.out.println(employee.getInfo());
            System.out.println("Бонус: " + employee.calculateBonus() + "руб.\n");
        }

        System.out.println("equals и hashCode:");
        Developer dev2 = new Developer("Иванов Иван Иванович", 150000, 2020, "Высшее", "Java");
        System.out.println("dev.equals(dev2): " + dev.equals(dev2));
        System.out.println("HashCode dev: " + dev.hashCode());
        System.out.println("HashCode dev2: " + dev2.hashCode());
    }
}
