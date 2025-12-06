package runner;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",         // ✅ path to .feature files
    glue = {"stepdefinitions"},                        // ✅ your step definitions package
    plugin = {
        "pretty",
        "html:target/cucumber-html-report.html",      // ✅ Cucumber basic report
        "json:target/cucumber.json",                  // ✅ for extent report and JSON output
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" // ✅ Extent report
    },
    monochrome = true
)
public class TestRunner {
}







