package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FurniturePage extends BasePage {

    private By showAllCategories =
            By.xpath("(//div[contains(normalize-space(.),'Show all Categories')])[6]");
    private By setteesBenches =
            By.xpath("//a[contains(text(),'Settees & Benches')]");
    private By furniturepageLogo = By.xpath("//h1[normalize-space()='Furniture']");
    private By seetsandbenchespageLogo = By.xpath("//h1[normalize-space()='Settees and Benches']");

    public FurniturePage(WebDriver driver) {
        super(driver);
    }

    public boolean clickShowAllCategories() throws InterruptedException {
        js.executeScript("arguments[0].scrollIntoView(true);",
                wait.until(ExpectedConditions.visibilityOfElementLocated(showAllCategories)));
        js.executeScript("arguments[0].click();", driver.findElement(showAllCategories));
        Thread.sleep(1000);
        return driver.findElement(furniturepageLogo).isDisplayed();
    }

    public boolean clickSetteesAndBenches() throws InterruptedException {

        wait.until(ExpectedConditions.elementToBeClickable(setteesBenches)).click();
        Thread.sleep(1000);
        return driver.findElement(seetsandbenchespageLogo).isDisplayed();

    }
}


