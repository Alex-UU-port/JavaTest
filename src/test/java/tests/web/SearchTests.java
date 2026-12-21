package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.HomePage;
import pages.web.SearchResultsPage;

// Тесты поиска на Gazeta.ru.
public class SearchTests extends WebBaseTest {

    @Test(description = "Поиск по запросу 'Москва' возвращает результаты")
    public void searchReturnsResults() {
        // Given: открыта главная страница, реклама убрана
        HomePage homePage = new HomePage(driver).open();
        homePage.waitForAdToDisappear();

        // When: вводим запрос и отправляем форму
        String query = "Москва";
        homePage.search(query);

        // Then: мы на странице поиска, в URL есть запрос, есть результаты
        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        Assert.assertTrue(resultsPage.isOnSearchPage(),
                "Не перешли на страницу поиска. URL: " + driver.getCurrentUrl());
        Assert.assertTrue(resultsPage.urlContainsQuery(query),
                "URL не содержит запрос. URL: " + driver.getCurrentUrl());
        Assert.assertTrue(resultsPage.hasSearchResults(),
                "На странице поиска нет результатов");
    }
}