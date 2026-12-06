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
