package CucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(features="src/test/java/features",
glue="stepDefinitions", monochrome = true, tags="@PlaceOrder or @OffersPage",
plugin= {"html:target/cucumber.html", "json:target/cucumber.json",
"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
"rerun:target/failed_scenarios.txt"})
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

/*Note:
install Jenkins : cmd --> java -jar jenkins.war -httpPort=8080

mvn test -Dcucumber.filter.tags="@smoke"
mvn test -Dcucumber.feature="path of the feature file" -Dbrowser=firefox

tags="@SmokeTest and @RegressionTest",
plugin = {"pretty", "html:target/cucumber.html","json:target/cucumber.json"}

 tags="@SmokeTest and @RegressionTest"
tags="@SmokeTest or @RegressionTest"
tags="not @RegressionTest"    */