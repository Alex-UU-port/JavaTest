package tests.mobile;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.mobile.SearchScreen;

// Тест поиска статьи в Wikipedia.
public class SearchTests extends MobileBaseTest {

    @Test(description = "Поиск статьи 'Moscow' возвращает результаты")
    public void searchMoscowReturnsResults() {
        // Given: открыт экран поиска
        SearchScreen searchScreen = new SearchScreen(driver);
        searchScreen.openSearch();
        Assert.assertTrue(searchScreen.isSearchScreenOpened(),
                "Экран поиска не открылся");

        // When: вводим запрос и отправляем
        searchScreen.enterQueryAndSubmit("Moscow");

        System.out.println("fragment_search_results: " +
                driver.findElements(By.id("org.wikipedia:id/fragment_search_results")).size());
        System.out.println("Moscow elements: " +
                driver.findElements(By.xpath("//*[contains(@text, 'Moscow')]")).size());
        System.out.println("Page source length: " + driver.getPageSource().length());

        // Then: появились результаты поиска с "Moscow"
        Assert.assertTrue(searchScreen.hasSearchResults(),
                "Результаты поиска не появились");
    }
}