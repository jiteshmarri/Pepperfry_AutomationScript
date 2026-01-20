package TestCase;

import PageObject.MetalBenchPage;
import TestBase.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class TC003_MetalBenchPage extends BaseClass {

    MetalBenchPage metal;
        @BeforeMethod
        public void init()
        {
            metal = new MetalBenchPage(driver);
        }

        @Test(priority = 1)
                public void printingCategory() throws InterruptedException {
           Boolean status=metal.printCategoryCounts();
           Assert.assertTrue(status);
        }
        @Test(priority = 2)
        public void applyMetal() throws InterruptedException {
           Boolean status= metal.applyMetalFilter();
            Assert.assertTrue(status);


        }
        @Test(priority = 3)
        public void captureScreenshorts() throws IOException, InterruptedException {
            Boolean status=metal.captureScreenshot();
            Assert.assertTrue(status);
        }

}
