package utils;

import org.openqa.selenium.WebDriver;
import pageObjects.PageObjectManager;

import java.io.IOException;
/* Great Dependency injection Class - Pico Container API
    Also it avoids creating Objects in StepDefinitions
     We are creating here, and we are injecting this class directly in the StepDefinition
     Because of the TestContextSetup injection in the Constructor of StepDefinition*/

public class TestContextSetup {
    public WebDriver driver;
    public String landingPageProductName;
    public PageObjectManager pageObjectManager;
    public TestBase testBase;
    public GenericUtils genericUtils;

    public TestContextSetup() throws IOException {
        testBase = new TestBase();
        pageObjectManager = new PageObjectManager(testBase.WebDriverManager());
        genericUtils = new GenericUtils(testBase.WebDriverManager());


    }
}

