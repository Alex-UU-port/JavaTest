package tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.WebDriverFactory;

// Базовый класс для всех веб-тестов.
// Здесь открываем браузер перед тестами и закрываем после.
public class WebBaseTest {

    // Драйвер браузера, доступен всем наследникам
    protected WebDriver driver;

    // Запускается один раз перед всеми тестами в классе
    @BeforeClass
    public void setUp() {
        driver = WebDriverFactory.createDriver();
    }

    // Запускается один раз после всех тестов в классе
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}