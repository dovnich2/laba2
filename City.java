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
