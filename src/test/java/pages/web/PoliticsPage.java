package pages.web;

import org.openqa.selenium.WebDriver;

// Page Object страницы раздела "Политика".
// Пока здесь только проверки URL и заголовка — этого достаточно для навигационного теста.
public class PoliticsPage extends BasePage {

    public PoliticsPage(WebDriver driver) {
        super(driver);
    }

    // Проверяем, что мы на странице раздела "Политика"
    public boolean isOnPoliticsPage() {
        return getCurrentUrl().contains("/politics/");
    }

    // Заголовок вкладки браузера
    public String getTitle() {
        return getPageTitle();
    }
}