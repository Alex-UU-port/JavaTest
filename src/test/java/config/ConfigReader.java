package config;

import java.io.InputStream;
import java.util.Properties;

// Класс читает настройки из файла config.properties.
// Нужен, чтобы не хардкодить URL и имя браузера в тестах.
public class ConfigReader {

    // Здесь храним все настройки после загрузки файла
    private static final Properties properties = new Properties();

    // Статический блок выполняется один раз при первом обращении к классу.
    // Загружаем файл config.properties из папки resources.
    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Файл config.properties не найден в resources");
            }
            properties.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Не удалось загрузить config.properties", e);
        }
    }

    // Возвращает значение по ключу
    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("В config.properties нет ключа: " + key);
        }
        return value;
    }

    // Отдельный метод для булевых значений (например, headless)
    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
