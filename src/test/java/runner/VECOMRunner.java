package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/velocityEcomFeature/Dashboardvalidation.feature"},
        glue = {"stepDefinition","hooks" },
        plugin = {"pretty"},
        publish = true
)


public class VECOMRunner extends AbstractTestNGCucumberTests {
}
