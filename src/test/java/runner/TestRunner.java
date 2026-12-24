package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(
        features = "src/test/java/feature",
        glue = {"stepDefinitions","hooks"},
        plugin = {
                "pretty",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        }

//tags = "@TC_AUTH_01 or @TC_Login_02 or @TC_003"

)


public class TestRunner extends AbstractTestNGCucumberTests {

}
