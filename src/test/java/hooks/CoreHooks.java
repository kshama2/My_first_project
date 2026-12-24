package hooks;

import driverSetUp.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import utility.ScreenshortUtility;

import java.io.IOException;

import static java.sql.DriverManager.getDriver;

public class CoreHooks extends DriverFactory {

    //if driver in the driverfactory is private
    private WebDriver driver ;

    @Before
    public void beforeScenario(Scenario scenario){

        //initilize the browser
        setup();

        this.driver = getDriver(); // if driver is private in the driverfactory
        System.out.println("browser launch for Scenario : "+scenario.getName());

    }

    @After
    public void afterScenario(Scenario scenario) throws IOException {

        if(scenario.isFailed()){
            System.out.println("Scenario failed : "+scenario.getName() );
            ScreenshortUtility.captureScreenshot(driver, scenario.getName());

        }

        tearDown();
        System.out.println("browser closed after scenario : "+scenario.getName());
    }

}
