package PageObject;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {

    private By closePopup = By.xpath("//a[@class='close-modal']");
    private By furnitureTab = By.xpath("//a[normalize-space()='Furniture']");
    private By nextPage = By.xpath("//h1[normalize-space()='Furniture']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean closePopup() throws InterruptedException {

        Thread.sleep(6000);
        actions.moveByOffset(100,100).click().build().perform();
        return true;
        }

    public boolean verifyTitle() {
        return driver.getTitle().contains("Online");
    }

    public boolean clickFurniture() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(furnitureTab));
        actions.moveToElement(driver.findElement(furnitureTab)).click().build().perform();
        Thread.sleep(1000);
        return driver.findElement(nextPage).isDisplayed();

    }
}




