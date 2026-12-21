package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.HomePage;
import pages.web.PoliticsPage;

// Тесты навигации по разделам сайта.
public class NavigationTests extends WebBaseTest {

    @Test(description = "Клик по меню 'Политика' открывает раздел политики")
    public void politicsMenuOpensPoliticsSection() {
        // Given: открыта главная страница
        HomePage homePage = new HomePage(driver).open();

        // Ждём, пока полноэкранная реклама исчезнет сама
        homePage.waitForAdToDisappear();

        // When: кликаем по пункту меню "Политика"
        homePage.openMenu();
        homePage.clickPoliticsMenuViaJs();
        PoliticsPage politicsPage = new PoliticsPage(driver);

        //System.out.println("Current URL: " + driver.getCurrentUrl());
        //System.out.println("Current Title: " + driver.getTitle());

        // Then: URL содержит /politics/, а заголовок — "Политика"
        Assert.assertTrue(politicsPage.isOnPoliticsPage(),
                "URL не содержит /politics/. Текущий URL: " + driver.getCurrentUrl());

        String title = politicsPage.getTitle().toLowerCase();
        Assert.assertTrue(title.contains("политическ"),
                "Заголовок не содержит 'политическ'. Заголовок: " + title);


    }
}