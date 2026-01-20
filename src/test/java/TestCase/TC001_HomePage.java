package TestCase;

import PageObject.HomePage;
import TestBase.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TC001_HomePage extends BaseClass {
    HomePage home;

    @BeforeClass
    public void init() {
         home = new HomePage(driver);
    }
    @Test(priority = 1)
    public void popupClose() throws InterruptedException {
        Assert.assertTrue(home.closePopup());
    }
    @Test(priority = 2)
    public void TitleCheck() {
        Assert.assertTrue(home.verifyTitle());

    }

}





