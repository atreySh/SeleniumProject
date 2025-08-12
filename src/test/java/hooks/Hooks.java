package hooks;

import base.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.*;

import java.io.File;
import org.apache.commons.io.FileUtils;

public class Hooks {

    @Before
    public void setUp() {
        DriverFactory.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
                File src = ts.getScreenshotAs(OutputType.FILE);
                File dest = new File("screenshots/" + scenario.getName().replaceAll(" ", "_") + ".png");
                FileUtils.copyFile(src, dest);
                System.out.println("Screenshot saved: " + dest.getAbsolutePath());
            } catch (Exception e) {
                System.out.println("Screenshot capture failed: " + e.getMessage());
            }
        }

        DriverFactory.quitDriver();
    }
}
