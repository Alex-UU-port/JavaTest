package tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.mobile.MainScreen;

public class MainScreenTests extends MobileBaseTest {

    @Test(description = "Главный экран Wikipedia отображается при запуске")
    public void mainScreenIsDisplayed() {
        MainScreen mainScreen = new MainScreen(driver);
        Assert.assertTrue(mainScreen.isMainScreenVisible(),
                "Нижняя навигация не видна на главном экране");
    }
}