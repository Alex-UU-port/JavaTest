package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import pages.mobile.MainScreen;
import utils.AppiumDriverFactory;

public class MobileBaseTest {

    protected AndroidDriver driver;

    @BeforeClass
    public void setUp() {
        driver = AppiumDriverFactory.createDriver();
        MainScreen mainScreen = new MainScreen(driver);
        mainScreen.skipOnboardingIfPresent();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}