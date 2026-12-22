package tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.mobile.SearchScreen;

// Третий мобильный сценарий: открытие статьи и проверка заголовка.
public class ArticleTests extends MobileBaseTest {

    @Test(description = "Открытие статьи 'Moscow' и проверка заголовка")
    public void openMoscowArticleAndCheckTitle() {
        // Given: открыт экран поиска
        SearchScreen searchScreen = new SearchScreen(driver);
        searchScreen.openSearch();
        Assert.assertTrue(searchScreen.isSearchScreenOpened(),
                "Экран поиска не открылся");

        // When: ищем "Moscow" и открываем первый результат
        searchScreen.enterQueryAndSubmit("Moscow");
        searchScreen.openFirstResult();

        // Then: открылась статья с заголовком, содержащим "Moscow"
        Assert.assertTrue(searchScreen.isArticleOpenedWithTitle("Moscow"),
                "Статья не открылась или заголовок не содержит 'Moscow'");
    }
}