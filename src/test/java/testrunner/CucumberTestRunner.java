package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/featuresWithTags"},
        tags = "not @perf",
        glue = {"stepdefinitions"},
        plugin = {"pretty", "html:target/cucumber-report.html"}
)

public class CucumberTestRunner extends AbstractTestNGCucumberTests {
}
