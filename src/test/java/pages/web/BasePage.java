package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

// Базовый класс для всех страниц сайта.
// Здесь собраны общие методы, которые пригодятся на любой странице:
// ожидание элемента, клик, ввод текста, проверка видимости.
public class BasePage {

    // Драйвер браузера — передаётся из теста
    protected WebDriver driver;

    // Явное ожидание. Ждём до 10 секунд, пока элемент не появится.
    protected WebDriverWait wait;

    // Конструктор: сохраняем драйвер и создаём ожидание
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Ждём, пока элемент станет видимым, и возвращаем его
    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Ждём, пока элемент станет кликабельным, и возвращаем его
    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Ждём, пока элемент появится в DOM (может быть ещё не видимым)
    protected WebElement waitForPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // Клик по элементу с ожиданием кликабельности
    protected void click(By locator) {
        waitForClickable(locator).click();
    }

    // Ввод текста в поле с ожиданием видимости
    protected void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    // Проверка, что элемент виден на странице
    protected boolean isVisible(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Получить текст элемента
    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    // Получить текущий URL страницы
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Получить заголовок вкладки браузера
    public String getPageTitle() {
        return driver.getTitle();
    }
}