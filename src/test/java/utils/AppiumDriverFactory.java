package utils;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

// Фабрика создаёт AndroidDriver с нужными capabilities из config.properties.
public class AppiumDriverFactory {

    // Создаём драйвер для Android-приложения
    public static AndroidDriver createDriver() {
        try {
            // Опции для UiAutomator2 драйвера
            UiAutomator2Options options = new UiAutomator2Options();

            // Берём параметры из config.properties
            options.setPlatformName(ConfigReader.get("appium.platformName"));
            options.setDeviceName(ConfigReader.get("appium.deviceName"));
            options.setAppPackage(ConfigReader.get("appium.appPackage"));
            options.setAppActivity(ConfigReader.get("appium.appActivity"));

            // Автоматически выдаём разрешения приложению
            options.setAutoGrantPermissions(true);

            // Не сбрасываем приложение между тестами (чтобы не терять состояние)
            options.setNoReset(false);

            // Сколько ждать запуска приложения
            options.setNewCommandTimeout(Duration.ofSeconds(120));

            // Адрес Appium Server
            URL serverUrl = new URL(ConfigReader.get("appium.server.url"));

            return new AndroidDriver(serverUrl, options);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Неверный URL Appium Server", e);
        }
    }
}