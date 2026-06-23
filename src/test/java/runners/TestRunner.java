package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepdefinitions","hooks"},
        monochrome = true,
        plugin = {
        		"pretty",
        		"html:target/CucumberReport.html"
        		
        },
        tags = "@smoke or @regression"
                
        
)

public class TestRunner extends AbstractTestNGCucumberTests {

}
