package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.HomePage;

// Первый тест: открываем главную Gazeta.ru и проверяем, что логотип виден.
public class LogoTest extends WebBaseTest {

    @Test(description = "Логотип виден на главной странице")
    public void logoIsVisible() {
        // Открываем главную страницу
        HomePage homePage = new HomePage(driver).open();

        // Проверяем, что логотип отображается
        Assert.assertTrue(homePage.isLogoVisible(),
                "Логотип не виден на главной странице");
    }
}