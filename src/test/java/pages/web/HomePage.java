package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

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

    // Открыть поле поиска, ввести запрос и отправить форму
    public void search(String query) {
        // Сначала открываем поле поиска, если оно ещё не открыто
        click(searchButtonOpen);
        // Вводим текст
        type(searchInput, query);
        // Нажимаем кнопку "Найти"
        click(searchSubmit);
    }

    // Заголовок вкладки браузера
    public String getTitle() {
        return getPageTitle();
    }

    // Текущий URL
    public String getUrl() {
        return getCurrentUrl();
    }
}