# laba2
# Куданов Никита БАС-22 — Лабораторная работа №2


# Задание 1

## Задача 1

### Текст задачи

Создать сущность «Точка», расположенную на двумерной плоскости. Точка описывается координатами X и Y и может возвращать текстовое представление вида `{X;Y}`. Необходимо создать три точки с разными координатами и вывести на экран их текстовое представление.

### Алгоритм решения

1. Создать класс `Point` с закрытыми целочисленными полями `x` и `y`.
2. В конструкторе принять обе координаты и сохранить их в полях объекта.
3. Реализовать методы получения и изменения координат. Изменение координат выполняется в уже существующем объекте, что необходимо также для решения задачи 2.1.
4. Переопределить `toString()` так, чтобы он возвращал строку `{X;Y}`.
5. В методе `main` создать точки `{3;5}`, `{25;6}`, `{7;8}` и вывести их на экран.

### Реализация

```java
// Представляет точку на двумерной плоскости
public class Point {
    private int x;
    private int y;

    // Создаёт точку с указанными координатами
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Возвращает координату X
    public int getX() {
        return x;
    }

    // Возвращает координату Y
    public int getY() {
        return y;
    }

    // Изменяет координату X существующей точки
    public void setX(int x) {
        this.x = x;
    }

    // Изменяет координату Y существующей точки
    public void setY(int y) {
        this.y = y;
    }

    // Возвращает точку в формате {X;Y}
    @Override
    public String toString() {
        return "{" + x + ";" + y + "}";
    }
}
```

Создание и вывод точек в `Main`:

```java
Point first = new Point(3, 5);
Point second = new Point(25, 6);
Point third = new Point(7, 8);
System.out.println(first);
System.out.println(second);
System.out.println(third);
```

## Задача 3

### Текст задачи

Создать сущность «Имя», которая описывается фамилией, личным именем и отчеством. Имя должно приводиться к строковому виду `Фамилия Имя Отчество`. Любой параметр может быть не задан, и в этом случае он не должен участвовать в формировании строки. Необходимо создать и вывести имена «Клеопатра», «Пушкин Александр Сергеевич» и «Маяковский Владимир».

### Алгоритм решения

1. Создать класс `FullName` с полями `surname`, `firstName` и `patronymic`.
2. В конструкторе очистить параметры от пробелов по краям, а пустые строки заменить на `null`.
3. В `toString()` последовательно добавлять фамилию, имя и отчество только в том случае, если соответствующий параметр задан.
4. Добавлять пробел только между существующими частями имени, чтобы не появлялись лишние пробелы.
5. Создать три требуемых объекта. Для отсутствующих частей имени передать `null`, после чего вывести объекты на экран.

### Реализация

```java
// Представляет фамилию, имя и отчество с поддержкой незаданных частей
public class FullName {
    private final String surname;
    private final String firstName;
    private final String patronymic;

    // Создаёт полное имя и нормализует переданные значения
    public FullName(String surname, String firstName, String patronymic) {
        this.surname = normalize(surname);
        this.firstName = normalize(firstName);
        this.patronymic = normalize(patronymic);
    }

    // Заменяет пустые строки на null и удаляет пробелы по краям
    private static String normalize(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    // Добавляет непустую часть имени с необходимым разделителем
    private static void appendPart(StringBuilder builder, String part) {
        if (part != null) {
            if (!builder.isEmpty()) {
                builder.append(' ');
            }
            builder.append(part);
        }
    }

    // Возвращает только заданные части имени без лишних пробелов
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        appendPart(result, surname);
        appendPart(result, firstName);
        appendPart(result, patronymic);
        return result.toString();
    }
}
```

Создание требуемых имён:

```java
FullName cleopatra = new FullName(null, "Клеопатра", null);
FullName pushkin = new FullName("Пушкин", "Александр", "Сергеевич");
FullName mayakovsky = new FullName("Маяковский", "Владимир", null);
```

# Задание 2

## Задача 1

### Текст задачи

Создать сущность «Линия», расположенную на двумерной плоскости и описываемую точками начала и конца. Для координат использовать класс `Point` из задачи 1.1. Текстовое представление должно иметь вид `Линия от {X1;Y1} до {X2;Y2}`.

Необходимо:

1. Создать линию 1 от точки `{1;3}` до точки `{23;8}`.
2. Создать горизонтальную линию 2 на высоте 10 от точки 5 до точки 25.
3. Создать линию 3, которая начинается там же, где линия 1, и заканчивается там же, где линия 2.
4. Изменить координаты первой и второй линий так, чтобы положение третьей линии автоматически изменилось в соответствии с пунктом 3.
5. Изменить координаты первой линии так, чтобы координаты третьей линии остались прежними.

### Алгоритм решения

1. Создать класс `Line` с полями `Point start` и `Point end`, конструктором, геттерами, сеттерами и методом `toString()`.
2. Создать первые две линии с самостоятельными объектами точек.
3. При создании третьей линии передать в конструктор ссылки `first.getStart()` и `second.getEnd()`. Таким образом, начало третьей линии и начало первой линии ссылаются на один объект, а конец третьей и конец второй — на другой общий объект.
4. Для первого изменения вызвать `setX()` и `setY()` у общих объектов точек. Поскольку ссылки разделяются между линиями, третья линия изменяется автоматически.
5. Для второго изменения вызвать `first.setStart(new Point(100, 100))`. Первая линия получает новый объект точки, а третья продолжает хранить ссылку на прежний объект, поэтому её координаты не меняются.

### Реализация

```java
import java.util.Objects;

// Представляет линию между двумя объектами точек
public class Line {
    private Point start;
    private Point end;

    // Создаёт линию по точкам начала и конца
    public Line(Point start, Point end) {
        this.start = Objects.requireNonNull(start, "Точка начала не может быть null");
        this.end = Objects.requireNonNull(end, "Точка конца не может быть null");
    }

    // Возвращает объект точки начала
    public Point getStart() {
        return start;
    }

    // Возвращает объект точки конца
    public Point getEnd() {
        return end;
    }

    // Заменяет объект точки начала
    public void setStart(Point start) {
        this.start = Objects.requireNonNull(start, "Точка начала не может быть null");
    }

    // Заменяет объект точки конца
    public void setEnd(Point end) {
        this.end = Objects.requireNonNull(end, "Точка конца не может быть null");
    }

    // Возвращает описание линии с координатами обеих точек
    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
}
```

Создание линий и оба способа изменения координат:

```java
Line first = new Line(new Point(1, 3), new Point(23, 8));
Line second = new Line(new Point(5, 10), new Point(25, 10));
Line third = new Line(first.getStart(), second.getEnd());

first.getStart().setX(2);
first.getStart().setY(4);
second.getEnd().setX(30);
second.getEnd().setY(12);

first.setStart(new Point(100, 100));
```

# Задание 3

## Задача 3

### Текст задачи

Создать сущность «Город», представляющую точку на карте. Город имеет название и набор путей к другим городам, где каждый путь представляет собой сочетание города назначения и стоимости поездки. Текстовое представление должно содержать название города и список связанных с ним городов в виде пар `название:стоимость`. Необходимо реализовать схему городов и путей из рисунка 2 условия.

Используемые направленные пути:

- `A → B: 5`, `B → A: 5`;
- `A → F: 1`;
- `F → B: 1`;
- `B → C: 3`, `C → B: 3`;
- `F → E: 2`, `E → F: 2`;
- `A → D: 6`, `D → A: 6`;
- `D → E: 2`;
- `D → C: 4`, `C → D: 4`.

### Алгоритм решения

1. Создать класс `City` с названием и картой `Map<City, Integer> routes`, где ключ — город назначения, а значение — стоимость пути.
2. Использовать `LinkedHashMap`, чтобы при выводе сохранялся порядок добавления маршрутов.
3. Реализовать метод `addRoute(City destination, int cost)` с проверкой города назначения и положительной стоимости.
4. В `toString()` выводить только название каждого города назначения и стоимость. Вызов `toString()` для связанных городов не используется, поэтому не возникает рекурсивного обхода всего графа.
5. Создать города A–F, добавить все пути согласно схеме и вывести каждый город со списком исходящих маршрутов.

### Реализация

```java
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;

// Представляет город и набор направленных путей к другим городам
public class City {
    private final String name;
    private final Map<City, Integer> routes;

    // Создаёт город с указанным названием без начальных путей
    public City(String name) {
        this(name, null);
    }

    // Создаёт город с названием и начальным набором путей
    public City(String name, Map<City, Integer> initialRoutes) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название города не может быть пустым");
        }
        this.name = name.trim();
        this.routes = new LinkedHashMap<>();
        if (initialRoutes != null) {
            initialRoutes.forEach(this::addRoute);
        }
    }

    // Возвращает название города
    public String getName() {
        return name;
    }

    // Возвращает неизменяемое представление набора путей
    public Map<City, Integer> getRoutes() {
        return Collections.unmodifiableMap(routes);
    }

    // Добавляет направленный путь и проверяет его параметры
    public void addRoute(City destination, int cost) {
        Objects.requireNonNull(destination, "Город назначения не может быть null");
        if (cost <= 0) {
            throw new IllegalArgumentException("Стоимость пути должна быть положительной");
        }
        routes.put(destination, cost);
    }

    // Возвращает название города и список исходящих путей
    @Override
    public String toString() {
        if (routes.isEmpty()) {
            return name + ": нет путей";
        }
        StringJoiner joiner = new StringJoiner(", ");
        routes.forEach((destination, cost) -> joiner.add(destination.getName() + ":" + cost));
        return name + " -> " + joiner;
    }
}
```

Построение схемы городов:

```java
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
```

Обратный маршрут `E → D` не добавляется, поэтому город E содержит только путь в F.

# Задание 4

## Задача 8

### Текст задачи

Изменить сущность «Город» из задачи 3.3 так, чтобы город можно было создать двумя способами: указав только название либо указав название и набор связанных с ним городов со стоимостями путей к ним.

### Алгоритм решения

1. Реализовать в `City` два конструктора: `City(String name)` и `City(String name, Map<City, Integer> initialRoutes)`.
2. Первый конструктор делегирует создание второму и передаёт `null` вместо начального набора путей.
3. Второй конструктор сохраняет название, создаёт пустую карту маршрутов и при наличии начального набора копирует его через `addRoute()`.
4. Продемонстрировать оба способа: создать Москву только по названию, а Тверь — с подготовленной картой пути в Москву стоимостью 170.
5. Добавить обратный путь и вывести оба города.

### Реализация

Перегруженные конструкторы класса `City`:

```java
// Создаёт город с указанным названием без начальных путей
public City(String name) {
    this(name, null);
}

// Создаёт город с названием и начальным набором путей
public City(String name, Map<City, Integer> initialRoutes) {
    if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("Название города не может быть пустым");
    }
    this.name = name.trim();
    this.routes = new LinkedHashMap<>();
    if (initialRoutes != null) {
        initialRoutes.forEach(this::addRoute);
    }
}
```

Использование обоих способов создания:

```java
City moscow = new City("Москва");
Map<City, Integer> routes = new LinkedHashMap<>();
routes.put(moscow, 170);
City tver = new City("Тверь", routes);
moscow.addRoute(tver, 170);
System.out.println(moscow);
System.out.println(tver);
```

# Задание 5

## Задача 5

### Текст задачи

Создать сущность «Дробь» с целочисленными числителем и знаменателем. Дробь создаётся с указанием обоих значений и имеет строковое представление `числитель/знаменатель`. Она должна поддерживать сложение, вычитание, умножение и деление с другой дробью или целым числом. Результатом каждой операции должна быть новая дробь, а исходные объекты не должны изменяться.

Необходимо создать несколько дробей, показать примеры использования методов и вычислить выражение:

```java
f1.sum(f2).div(f3).minus(5)
```

### Алгоритм решения

1. Создать класс `Fraction` с неизменяемыми полями `numerator` и `denominator`.
2. В конструкторе запретить нулевой знаменатель. Если знаменатель отрицательный, перенести знак в числитель.
3. Найти наибольший общий делитель алгоритмом Евклида и сократить дробь.
4. Реализовать операции с дробями `a/b` и `c/d` по формулам:
   - сложение: `(a * d + c * b) / (b * d)`;
   - вычитание: `(a * d - c * b) / (b * d)`;
   - умножение: `(a * c) / (b * d)`;
   - деление: `(a * d) / (b * c)`.
5. Реализовать перегруженные методы для целого числа `n`, представляя его как дробь `n/1`.
6. Каждый метод возвращает новый объект `Fraction`, поэтому исходные дроби остаются неизменными.
7. В `main` использовать `f1 = 1/3`, `f2 = 2/5`, `f3 = 3/4`, вывести примеры всех операций и результат выражения. Для выбранных значений результат равен `-181/45`.

### Реализация

```java
import java.util.Objects;

// Представляет неизменяемую рациональную дробь
public class Fraction {
    private final int numerator;
    private final int denominator;

    // Создаёт сокращённую дробь и проверяет знаменатель
    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        int sign = denominator < 0 ? -1 : 1;
        int divisor = greatestCommonDivisor(numerator, denominator);
        this.numerator = sign * numerator / divisor;
        this.denominator = sign * denominator / divisor;
    }

    // Вычисляет наибольший общий делитель алгоритмом Евклида
    private static int greatestCommonDivisor(int first, int second) {
        int a = Math.abs(first);
        int b = Math.abs(second);
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a == 0 ? 1 : a;
    }

    // Возвращает сумму текущей и переданной дробей
    public Fraction sum(Fraction other) {
        Objects.requireNonNull(other, "Вторая дробь не может быть null");
        return new Fraction(numerator * other.denominator + other.numerator * denominator, denominator * other.denominator);
    }

    // Возвращает сумму текущей дроби и целого числа
    public Fraction sum(int value) {
        return new Fraction(numerator + value * denominator, denominator);
    }

    // Возвращает разность текущей и переданной дробей
    public Fraction minus(Fraction other) {
        Objects.requireNonNull(other, "Вторая дробь не может быть null");
        return new Fraction(numerator * other.denominator - other.numerator * denominator, denominator * other.denominator);
    }

    // Возвращает разность текущей дроби и целого числа
    public Fraction minus(int value) {
        return new Fraction(numerator - value * denominator, denominator);
    }

    // Возвращает произведение текущей и переданной дробей
    public Fraction mul(Fraction other) {
        Objects.requireNonNull(other, "Вторая дробь не может быть null");
        return new Fraction(numerator * other.numerator, denominator * other.denominator);
    }

    // Возвращает произведение текущей дроби и целого числа
    public Fraction mul(int value) {
        return new Fraction(numerator * value, denominator);
    }

    // Возвращает частное текущей и переданной дробей
    public Fraction div(Fraction other) {
        Objects.requireNonNull(other, "Вторая дробь не может быть null");
        return new Fraction(numerator * other.denominator, denominator * other.numerator);
    }

    // Возвращает частное текущей дроби и целого числа
    public Fraction div(int value) {
        return new Fraction(numerator, denominator * value);
    }

    // Возвращает дробь в формате числитель/знаменатель
    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }
}
```

Вычисление итогового выражения:

```java
Fraction f1 = new Fraction(1, 3);
Fraction f2 = new Fraction(2, 5);
Fraction f3 = new Fraction(3, 4);
Fraction result = f1.sum(f2).div(f3).minus(5);
System.out.println("f1.sum(f2).div(f3).minus(5) = " + result);
```


