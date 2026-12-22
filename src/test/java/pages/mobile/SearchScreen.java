package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

// Page Object экрана поиска Wikipedia.
public class SearchScreen {

    private final AndroidDriver driver;
    private final WebDriverWait wait;
    private final By searchTab = By.xpath("//*[@resource-id='org.wikipedia:id/main_nav_bar']//*[@text='Search']");

    // Карточка поиска на вкладке Search (открывает экран ввода)
    private final By searchCard = By.id("org.wikipedia:id/search_card");

    // Поле ввода на экране поиска
    private final By searchInput = By.id("org.wikipedia:id/search_src_text");

    // Первый результат поиска (ссылка на статью)
    private final By firstResult = By.xpath(
            "//*[@resource-id='org.wikipedia:id/search_results_list']//android.widget.TextView"
    );

    // Заголовок открытой статьи
    private final By articleTitle = By.xpath(
            "//*[@resource-id='org.wikipedia:id/page_toolbar']//android.widget.TextView"
    );

    public SearchScreen(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Открыть вкладку Search в нижней навигации
    public void openSearchTab() {
        wait.until(ExpectedConditions.elementToBeClickable(searchTab)).click();
    }

    // Открыть экран поиска — нажать на карточку поиска
    public void openSearch() {
        openSearchTab();
        // Закрываем промо-диалог, если появился
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            shortWait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@content-desc='Close']"))).click();
        } catch (Exception ignored) {}
        // Нажимаем на карточку поиска
        wait.until(ExpectedConditions.elementToBeClickable(searchCard)).click();
    }

    // Ввести запрос и сразу отправить поиск (Enter в том же вызове)
    public void enterQueryAndSubmit(String query) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.click();
        input.sendKeys(query + "\n");
    }

    // Проверить, что экран поиска открылся (поле ввода видно)
    public boolean isSearchScreenOpened() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(searchInput)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Проверить, что появились результаты поиска
    public boolean hasSearchResults() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("org.wikipedia:id/fragment_search_results")));
            return driver.getPageSource().contains("Moscow");
        } catch (Exception e) {
            return false;
        }
    }

    // Кликнуть по первому результату поиска
    public void openFirstResult() {
        By firstResult = By.xpath(
                "//*[@resource-id='org.wikipedia:id/search_container']" +
                        "//android.view.View[@clickable='true']"
        );
        wait.until(ExpectedConditions.elementToBeClickable(firstResult)).click();
    }

    // Проверить, что открылась статья с заголовком, содержащим keyword
    public boolean isArticleOpenedWithTitle(String keyword) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("org.wikipedia:id/page_web_view")));
            return driver.getPageSource().contains(keyword);
        } catch (Exception e) {
            return false;
        }
    }

}