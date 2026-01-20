package TestCase;

import PageObject.FurniturePage;
import PageObject.HomePage;
import TestBase.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TC002_FurniturePage extends BaseClass {
    HomePage home;
    FurniturePage furniture;

    @BeforeClass
    public void init() {
        home = new HomePage(driver);
        furniture = new FurniturePage(driver);
    }

    @Test(priority = 1)
    public void clickFurnitureLink() throws InterruptedException {
        Boolean status=home.clickFurniture();
        Assert.assertTrue(status);
    }

    @Test(priority = 2)
    public void clikonShowCategories() throws InterruptedException {
        Boolean status=furniture.clickShowAllCategories();
        Assert.assertTrue(status);

    }

    @Test(priority = 3)
    public void clickSeetsAndBench() throws InterruptedException {
        Boolean status=furniture.clickSetteesAndBenches();
        Assert.assertTrue(status);
    }
}