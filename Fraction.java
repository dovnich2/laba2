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
