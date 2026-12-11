import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        Employer[] staff = {
                new Developer("Иванов Иван Иванович", 150000, 2020, "Высшее", "Java"),
                new Developer("Мартынов Антон Львович", 20000, 2015, "Высшее", "Python"),

                new Teacher("Петров Петр Петрович", 80000, 2015, "Высшее", "Программирование"),
                new Teacher("Смирнова Софья Сергеевна", 50000, 2023, "Высшее", "Экономика"),

                new Manager("Пупкин Василий Александрович", 100000, 2018, "MBA", "Отдел продаж"),
                new Manager("Соколовская Кристина Михайловна", 150000, 2011, "MBA", "Отдел маркетинга")
        };

        double totalBonus = 0;
        for (Employer e: staff) {
            System.out.println(e);

            double bonus = e.calculateBonus();
            System.out.println("Бонус: " + bonus + "руб.\n");

            totalBonus += bonus;
        }

        System.out.println("Суммарный бонус всей компании: " + totalBonus + "руб.");
        System.out.println("Количество сотрудников: " + staff.length);
        System.out.printf("Средний бонус на сотрудника: %.2f руб.", totalBonus / staff.length);
    }
}
