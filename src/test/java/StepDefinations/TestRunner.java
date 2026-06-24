package StepDefinations;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.Cucumber;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/Features", 
glue= {"StepDefinations"},
monochrome = true,
plugin = {"pretty","junit:target/JunitReport/report.xml",
		"html:target/HtmlReports/report.html",
		"json:target/jsonReport/report.json"},
tags = "@registerUser",
dryRun = false
)
public class TestRunner {

}
