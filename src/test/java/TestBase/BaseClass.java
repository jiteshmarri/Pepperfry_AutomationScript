package TestBase;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class BaseClass {
    protected static WebDriver driver;
    protected Properties props ;
    public Logger logger;

    @BeforeSuite
    @Parameters("browser")
    public void setup(@Optional("chrome") String browser) throws IOException {
        props = new Properties();

        try (FileInputStream input = new FileInputStream("C:\\Users\\2457235\\IdeaProjects\\Mini_pro\\src\\test\\resources\\config.properties") {
        }) {
            if (input == null) {
                throw new IOException("config.properties not found on classpath (expected under src/test/resources)");
            }
            props.load(input);
        }
        if(browser.equals("chrome"))
        {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-popup-blocking");
            driver=new ChromeDriver();
        }
        else if(browser.equals("edge")){
            driver=new EdgeDriver();
        }
        //driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.get(props.getProperty("url"));
    }

    @AfterSuite
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}

