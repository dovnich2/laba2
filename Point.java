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
