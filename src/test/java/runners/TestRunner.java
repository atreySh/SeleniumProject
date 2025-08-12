package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",           // Path to .feature files
    glue = {"stepdefinitions", "hooks"},                // Step defs + Hooks
    plugin = {
        "pretty",
        "html:reports/cucumber-report.html",            // HTML report
        "json:reports/cucumber-report.json",
        
    },
    monochrome = true,
    dryRun = false
)
public class TestRunner extends AbstractTestNGCucumberTests {
   
}
