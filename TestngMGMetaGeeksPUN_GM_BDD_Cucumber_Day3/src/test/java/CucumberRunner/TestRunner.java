package CucumberRunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features= {"src/test/java/CucumberFeatures/"},
glue="StepDef_cucumberio",tags="@tag1",
plugin= {
		
		"html:target/cucumber-reports/cucumber.html",
		"json:target/cucumber-reports/cucumberjson.json",
		"junit:target/cucumber-reports/cucumberxml.xml"
}

)
public class TestRunner extends AbstractTestNGCucumberTests{
	
}

