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
