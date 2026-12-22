package tests.mobile;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.mobile.SearchScreen;

// Третий мобильный сценарий: открытие статьи и проверка заголовка.
public class ArticleTests extends MobileBaseTest {

    @Test(description = "Открытие статьи 'Moscow'")
    public void openMoscowArticle() {
        SearchScreen searchScreen = new SearchScreen(driver);
        searchScreen.openSearch();
        Assert.assertTrue(searchScreen.isSearchScreenOpened(),
                "Экран поиска не открылся");

        searchScreen.enterQueryAndSubmit("Moscow");
        searchScreen.openFirstResult();

        Assert.assertTrue(searchScreen.isArticleOpened(),
                "Статья не открылась");
    }
}