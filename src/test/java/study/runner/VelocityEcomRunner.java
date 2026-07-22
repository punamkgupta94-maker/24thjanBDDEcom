package study.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = {"src/test/resources/features/velocityEcomLogin.feature"},
        glue = {"study/stepDefinition", "study/hooks"},
        publish = true,
       plugin = {"pretty"}
)

public class VelocityEcomRunner extends AbstractTestNGCucumberTests {





}
