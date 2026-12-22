package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

// Page Object главного экрана Wikipedia.
public class MainScreen {

    private final AndroidDriver driver;
    private final WebDriverWait wait;

    // Кнопка "Вперёд" на шагах онбординга
    private final By forwardButton = By.xpath("//*[@content-desc='Forward']");

    // Кнопка "Skip" на последнем шаге онбординга
    private final By skipButton = By.xpath("//*[@text='Skip']");

    // Нижняя навигационная панель — подтверждает, что главный экран загрузился
    private final By mainNavBar = By.id("org.wikipedia:id/main_nav_bar");

    public MainScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Проходим онбординг: сначала Forward, на последнем шаге — Skip.
    // Если онбординга нет — сразу ждём главный экран.
    public void skipOnboardingIfPresent() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // Проходим до 6 шагов онбординга
        for (int i = 0; i < 6; i++) {
            // Если главный экран уже виден — выходим
            if (!driver.findElements(mainNavBar).isEmpty()) {
                return;
            }

            // Пробуем нажать Skip (на последнем шаге)
            if (tryClick(skipButton, shortWait)) {
                sleep(500);
                continue;
            }

            // Пробуем нажать Forward (на первых шагах)
            if (tryClick(forwardButton, shortWait)) {
                sleep(800);
                continue;
            }

            // Ни одной кнопки нет — возможно, онбординг закончился
            break;
        }

        // Ждём, пока главный экран загрузится
        try {
            WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(15));
            longWait.until(ExpectedConditions.visibilityOfElementLocated(mainNavBar));
        } catch (Exception ignored) {}
    }

    // Пытается кликнуть по элементу. Возвращает true, если клик удался.
    private boolean tryClick(By locator, WebDriverWait shortWait) {
        try {
            WebElement el = shortWait.until(
                    ExpectedConditions.elementToBeClickable(locator));
            el.click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {}
    }

    // Проверяем, что главный экран загрузился — видна нижняя навигация
    public boolean isMainScreenVisible() {
        try {
            WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(15));
            return longWait.until(
                    ExpectedConditions.visibilityOfElementLocated(mainNavBar)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}