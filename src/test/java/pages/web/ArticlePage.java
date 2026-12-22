package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// Page Object страницы статьи
public class ArticlePage extends BasePage {

    // Заголовок статьи
    private final By articleTitle = By.cssSelector("h1");

    public ArticlePage(WebDriver driver) {
        super(driver);
    }

    // Проверяем, что мы на странице статьи (URL заканчивается на .shtml)
    public boolean isOnArticlePage() {
        return getCurrentUrl().contains(".shtml");
    }

    // Получаем заголовок статьи
    public String getArticleTitle() {
        return getText(articleTitle);
    }
}