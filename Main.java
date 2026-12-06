import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Демонстрирует решение всех задач пятого варианта
public class Main {
    // Последовательно запускает демонстрацию каждой задачи
    public static void main(String[] args) {
        System.out.println("Лабораторная работа №2, вариант 5");
        demonstratePoints(); // Запуск задачи 1.1
        demonstrateNames(); // Запуск задачи 1.3
        demonstrateLines(); // Запуск задачи 2.1
        demonstrateCities(); // Запуск задачи 3.3
        demonstrateCityConstructors(); // Запуск задачи 4.8
        demonstrateFractions(); // Запуск задачи 5.5
    }

    // Выводит заголовок текущей задачи
    private static void printTitle(String title) {
        System.out.println(title);
    }

    // Демонстрирует создание и вывод точек
    private static void demonstratePoints() {
        printTitle("Задание 1, задача 1: точки");
        Point first = new Point(3, 5);
        Point second = new Point(25, 6);
        Point third = new Point(7, 8);
        System.out.println(first);
        System.out.println(second);
        System.out.println(third);
    }

    // Демонстрирует вывод имён с разным набором параметров
    private static void demonstrateNames() {
        printTitle("Задание 1, задача 3: имена");
        FullName cleopatra = new FullName(null, "Клеопатра", null);
        FullName pushkin = new FullName("Пушкин", "Александр", "Сергеевич");
        FullName mayakovsky = new FullName("Маяковский", "Владимир", null);
        System.out.println(cleopatra);
        System.out.println(pushkin);
        System.out.println(mayakovsky);
    }

    // Демонстрирует общие и независимые точки трёх линий
    private static void demonstrateLines() {
        printTitle("Задание 2, задача 1: линии");
        Line first = new Line(new Point(1, 3), new Point(23, 8));
        Line second = new Line(new Point(5, 10), new Point(25, 10));
        Line third = new Line(first.getStart(), second.getEnd());
        System.out.println("Исходная линия 1: " + first);
        System.out.println("Исходная линия 2: " + second);
        System.out.println("Исходная линия 3: " + third);

        first.getStart().setX(2);
        first.getStart().setY(4);
        second.getEnd().setX(30);
        second.getEnd().setY(12);
        System.out.println("\nПосле изменения координат общих точек:");
        System.out.println("Линия 1: " + first);
        System.out.println("Линия 2: " + second);
        System.out.println("Линия 3: " + third);

        first.setStart(new Point(100, 100));
        System.out.println("\nПосле замены объекта точки у линии 1:");
        System.out.println("Линия 1: " + first);
        System.out.println("Линия 3: " + third);
    }

    // Демонстрирует построение схемы городов и направленных путей
    private static void demonstrateCities() {
        printTitle("Задание 3, задача 3: города и пути");
        City a = new City("A");
        City b = new City("B");
        City c = new City("C");
        City d = new City("D");
        City e = new City("E");
        City f = new City("F");

        a.addRoute(b, 5);
        b.addRoute(a, 5);
        a.addRoute(f, 1);
        f.addRoute(b, 1);
        b.addRoute(c, 3);
        c.addRoute(b, 3);
        f.addRoute(e, 2);
        e.addRoute(f, 2);
        a.addRoute(d, 6);
        d.addRoute(a, 6);
        d.addRoute(e, 2);
        d.addRoute(c, 4);
        c.addRoute(d, 4);

        List.of(a, b, c, d, e, f).forEach(System.out::println);
    }

    // Демонстрирует оба конструктора класса City
    private static void demonstrateCityConstructors() {
        printTitle("Задание 4, задача 8: способы создания городов");
        City moscow = new City("Москва");
        Map<City, Integer> routes = new LinkedHashMap<>();
        routes.put(moscow, 170);
        City tver = new City("Тверь", routes);
        moscow.addRoute(tver, 170);
        System.out.println(moscow);
        System.out.println(tver);
    }

    // Демонстрирует операции с дробями и целыми числами
    private static void demonstrateFractions() {
        printTitle("Задание 5, задача 5: дроби");
        Fraction f1 = new Fraction(1, 3);
        Fraction f2 = new Fraction(2, 5);
        Fraction f3 = new Fraction(3, 4);
        System.out.println("f1 = " + f1 + ", f2 = " + f2 + ", f3 = " + f3);

        System.out.println(f1 + " + " + f2 + " = " + f1.sum(f2));
        System.out.println(f1 + " - " + f2 + " = " + f1.minus(f2));
        System.out.println(f1 + " * " + f2 + " = " + f1.mul(f2));
        System.out.println(f1 + " / " + f2 + " = " + f1.div(f2));
        System.out.println(f1 + " + 2 = " + f1.sum(2));
        System.out.println(f1 + " - 1 = " + f1.minus(1));
        System.out.println(f1 + " * 2 = " + f1.mul(2));
        System.out.println(f1 + " / 2 = " + f1.div(2));

        Fraction result = f1.sum(f2).div(f3).minus(5);
        System.out.println("f1.sum(f2).div(f3).minus(5) = " + result);
    }
}
