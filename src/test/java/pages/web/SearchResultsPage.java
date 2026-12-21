package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// Page Object страницы результатов поиска Gazeta.ru.
public class SearchResultsPage extends BasePage {

    // Ссылки на статьи в результатах поиска
    private final By resultLinks = By.cssSelector("a[href*='.shtml']");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    // Проверяем, что мы на странице поиска
    public boolean isOnSearchPage() {
        return getCurrentUrl().contains("search.shtml");
    }

    // Проверяем, что в URL есть текст запроса.
    // URL может содержать кириллицу в закодированном виде (%D0%9C...), поэтому декодируем.
    public boolean urlContainsQuery(String query) {
        try {
            String decodedUrl = java.net.URLDecoder.decode(getCurrentUrl(), "UTF-8");
            return decodedUrl.contains(query);
        } catch (Exception e) {
            return getCurrentUrl().contains(query);
        }
    }

    // Проверяем, что в результатах есть хотя бы одна ссылка на статью
    public boolean hasSearchResults() {
        return !driver.findElements(resultLinks).isEmpty();
    }

    // Заголовок вкладки
    public String getTitle() {
        return getPageTitle();
    }
}