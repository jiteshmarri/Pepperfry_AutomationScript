
package PageObject;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class MetalBenchPage extends BasePage {
    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    private By benches = By.xpath("//div[contains(text(),'Benches')]/following-sibling::div");
    private By settees = By.xpath("//div[contains(text(),'Settees')]/following-sibling::div");
    private By recamiers = By.xpath("//div[contains(text(),'Recamiers')]/following-sibling::div");
    private By moreFilters = By.xpath("//span[contains(text(),'More Filters')]");
    private By material = By.xpath("//accordion-heading[contains(text(),' Material ')]");
    private By metal = By.xpath("//label[@for='Metal']");
    private By apply = By.xpath("//span[text()='APPLY']");
    private By totalShowing = By.xpath("//div[contains(text(),'Showing')]");
    private By productSection =
            By.xpath("//div[@class='clip-product-listing-container container ng-star-inserted']");
    private By seetsandbenchespageLogo = By.xpath("//h1[normalize-space()='Settees and Benches']");


    public MetalBenchPage(WebDriver driver) {
        super(driver);
    }

    public Boolean printCategoryCounts() throws InterruptedException {
        String ben=wait.until(ExpectedConditions.visibilityOfElementLocated(benches)).getText();
        String seete=wait.until(ExpectedConditions.visibilityOfElementLocated(settees)).getText();
        String recamier=wait.until(ExpectedConditions.visibilityOfElementLocated(recamiers)).getText();

        System.out.println("Benches: " + ben);
        System.out.println("Settees: " + seete);
        System.out.println("Recamiers: " + recamier);
        Thread.sleep(1000);
        return driver.findElement(seetsandbenchespageLogo).isDisplayed();


    }

    public boolean applyMetalFilter() throws InterruptedException {
        js.executeScript("arguments[0].click();", driver.findElement(moreFilters));
        driver.findElement(material).click();
        js.executeScript("arguments[0].click();", driver.findElement(metal));
        driver.findElement(apply).click();
        Thread.sleep(1000);
        return driver.findElement(seetsandbenchespageLogo).isDisplayed();

    }

    public boolean captureScreenshot() throws IOException, InterruptedException {
        WebElement totalEl=wait.until(ExpectedConditions.visibilityOfElementLocated(totalShowing));
        String total=wait.until(ExpectedConditions.visibilityOfElementLocated(totalShowing)).getText();
        System.out.println("Total Number of Settees and Benches after Filters:- "+total.charAt(10) );
//      WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(productSection));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", totalEl);
        Thread.sleep(5000);
        TakesScreenshot ts=(TakesScreenshot)driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File folder = new File("ScreenShots");
        if (!folder.exists()) folder.mkdir();
        FileUtils.copyFile(src, new File("./ScreenShots/pepperfry_metal_bench.png"));
        Thread.sleep(1000);
        return driver.findElement(seetsandbenchespageLogo).isDisplayed();
    }
}
