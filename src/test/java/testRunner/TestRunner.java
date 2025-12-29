package testRunner;
import io.cucumber.testng.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/java/features/login.feature",
        glue = "ga.stepDefinitions", plugin = {"pretty", "html:target/cucumber-report.html", "json:target/cucumber-report.json"},
        monochrome = true
)

public class TestRunner {

// For Plan cucumber report with Junit use
// @RunWith(Cucumber.class)

// For serenity report with Junit use
// @RunWith(CucumberWithSerenity.class)

}