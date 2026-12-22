package tests.web;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.HomePage;
import pages.web.SearchResultsPage;

// Тесты поиска на Gazeta.ru.
public class SearchTests extends WebBaseTest {

    // Наборы данных для параметризации: несколько поисковых запросов
    @DataProvider(name = "searchQueries")
    public Object[][] searchQueries() {
        return new Object[][] {
                {"Москва"},
                {"Россия"},
                {"Новости"}
        };
    }

    @Test(dataProvider = "searchQueries",
            description = "Поиск по запросу возвращает результаты")
    public void searchReturnsResults(String query) {
        // Given: открыта главная страница, реклама убрана
        HomePage homePage = new HomePage(driver).open();
        homePage.waitForAdToDisappear();

        // When: вводим запрос и отправляем форму
        homePage.search(query);

        // Then: мы на странице поиска, в URL есть запрос, есть результаты
        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        Assert.assertTrue(resultsPage.isOnSearchPage(),
                "Не перешли на страницу поиска. URL: " + driver.getCurrentUrl());
        Assert.assertTrue(resultsPage.urlContainsQuery(query),
                "URL не содержит запрос. URL: " + driver.getCurrentUrl());
        Assert.assertTrue(resultsPage.hasSearchResults(),
                "На странице поиска нет результатов для запроса: " + query);
    }
}