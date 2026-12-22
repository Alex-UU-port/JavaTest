package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.ArticlePage;
import pages.web.HomePage;

// Тесты перехода на статью с главной страницы
public class ArticleTests extends WebBaseTest {

    @Test(description = "Клик по первой статье открывает страницу статьи с заголовком")
    public void clickFirstArticleOpensArticlePage() {
        // Given: открыта главная страница, реклама убрана
        HomePage homePage = new HomePage(driver).open();
        homePage.waitForAdToDisappear();

        // When: кликаем по первой статье
        homePage.clickFirstArticle();
        ArticlePage articlePage = new ArticlePage(driver);

        // Then: мы на странице статьи, заголовок не пустой
        Assert.assertTrue(articlePage.isOnArticlePage(),
                "Не перешли на страницу статьи. URL: " + driver.getCurrentUrl());

        String title = articlePage.getArticleTitle();
        Assert.assertFalse(title.isEmpty(),
                "Заголовок статьи пустой");
        Assert.assertTrue(title.length() > 10,
                "Заголовок статьи слишком короткий: " + title);
    }
}