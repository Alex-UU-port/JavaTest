package utils;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

// Фабрика создаёт WebDriver в зависимости от настроек
// Пока только Chrome, но структура готова к добавлению других браузеров
public class WebDriverFactory {

    // Создаёт новый экземпляр WebDriver
    public static WebDriver createDriver() {
        String browser = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");


        switch (browser) {
            case "chrome":
                return createChromeDriver(headless);
            default:
                throw new RuntimeException("Браузер не поддерживается: " + browser);
        }
    }

    // Настройка Chrome
    private static WebDriver createChromeDriver(boolean headless) {
        // WebDriverManager сам скачает подходящий ChromeDriver
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        // Если в конфиге headless=true, браузер будет работать без окна
        if (headless) {
            options.addArguments("--headless=new");
        }

        // Стандартные аргументы, чтобы браузер вёл себя стабильно
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        // Ждём только DOMContentLoaded, а не полную загрузку всех рекламных скриптов
        options.setPageLoadStrategy(org.openqa.selenium.PageLoadStrategy.EAGER);

        return new ChromeDriver(options);
    }
}