package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

// Page Object главной страницы Gazeta.ru.
// Локаторы взяты из реальной вёрстки сайта.
public class HomePage extends BasePage {

    // Логотип в шапке сайта
    private final By logo = By.id("_id_gazeta_logo");

    // Пункт меню "Политика" в верхней навигации
    private final By politicsMenu = By.cssSelector(".b_header-menu-content a[href='/politics/']");

    // Кнопка, которая открывает поле поиска
    private final By searchButtonOpen = By.cssSelector(".b_search-btn");

    // Само поле поиска (появляется после клика на кнопку выше)
    private final By searchInput = By.id("_id_gazeta_searcharea_text");

    // Кнопка "Найти" (отправка формы поиска)
    private final By searchSubmit = By.cssSelector(".b_search-form-submit");

    // Конструктор
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Открыть главную страницу
    public HomePage open() {
        driver.get("https://www.gazeta.ru");
        return this;
    }

    // Проверка, что логотип виден
    public boolean isLogoVisible() {
        return isVisible(logo);
    }

    // Клик по пункту меню "Политика"
    public void clickPoliticsMenu() {
        click(politicsMenu);
    }

    // Выполняем поиск: открываем поле, вводим запрос, отправляем форму.
    // Клики через JS — чтобы реклама не перехватывала.
    public void search(String query) {
        // Открываем поле поиска
        var openBtn = waitForPresent(searchButtonOpen);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", openBtn);

        // Вводим текст
        type(searchInput, query);

        // Отправляем форму
        var submitBtn = waitForPresent(searchSubmit);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);
    }

    // Ссылка на первую статью на главной странице
    private final By firstArticleLink = By.cssSelector("a[href*='.shtml']");

    // Клик по первой статье на главной странице (через JS, чтобы реклама не мешала)
    public void clickFirstArticle() {
        var article = waitForPresent(firstArticleLink);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", article);
    }

    // Заголовок вкладки браузера
    public String getTitle() {
        return getPageTitle();
    }

    // Убираем полноэкранную рекламу, если она есть.
    // Ищем элементы, которые перекрывают страницу, и скрываем их через JS.
    public void closeFullscreenAdIfPresent() {
        try {
            // Подставьте сюда селектор рекламного оверлея, который найдёте через F12.
            // Например, это может быть div с классом, содержащим "fullscreen" или "overlay".
            String script = "document.querySelectorAll('div[class*=\"fullscreen\"], div[class*=\"overlay\"], div[id*=\"banner\"]').forEach(el => el.style.display = 'none');";
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(script);
        } catch (Exception e) {
            // Если что-то пошло не так — просто игнорируем, тест продолжит работу
        }
    }

    // Если на странице есть полноэкранная реклама — ждём, пока она исчезнет сама.
    // На Gazeta.ru реклама закрывается автоматически примерно через 10 секунд.
    // Если рекламы нет — метод сразу завершается.
    public void waitForAdToDisappear() {
        // Ищем элементы, похожие на полноэкранную рекламу.
        // Селектор может потребовать уточнения через F12.
        By adOverlay = By.cssSelector("div[id*='banner_fullscreen'], div[class*='fullscreen']");

        // Быстрая проверка: есть ли реклама сейчас
        if (driver.findElements(adOverlay).isEmpty()) {
            return;
        }

        // Если реклама есть — ждём до 15 секунд, пока она исчезнет
        try {
            WebDriverWait adWait = new WebDriverWait(driver, Duration.ofSeconds(12));
            adWait.until(ExpectedConditions.invisibilityOfElementLocated(adOverlay));
        } catch (Exception e) {
            // Если реклама так и не исчезла — просто продолжаем, тест сам упадёт, если что-то не так
        }
    }

    // Открываем верхнее меню, если оно скрыто (кнопка-бургер)
    public void openMenu() {
        By menuButton = By.id("_id_gazeta_menubtn");
        if (isVisible(menuButton)) {
            click(menuButton);
        }
    }

    // Клик по пункту меню "Политика" через JavaScript.
    // Обходит проверку перехвата — реклама не мешает.
    public void clickPoliticsMenuViaJs() {
        var menu = waitForPresent(politicsMenu);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", menu);
    }

    // Текущий URL
    public String getUrl() {
        return getCurrentUrl();
    }
}