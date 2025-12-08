package runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "stepDefinitions",
    plugin = {
        "pretty",
        "json:target/cucumber.json",
        "html:target/cucumber-html-report",
        "junit:target/cucumber.xml"
    }
)
public class Runner {
}
