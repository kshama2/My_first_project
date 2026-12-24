package driverSetUp;

import config.ConfigReader;
import config.EnvironmentConfig;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class DriverFactory {

    public static WebDriver driver;
    public static EnvironmentConfig environmentConfig;

    public static void setup(){

        environmentConfig = ConfigReader.getActiveEnvironment();

        if(environmentConfig.getBrowserName().equalsIgnoreCase("chrome")){

            ChromeOptions options = new ChromeOptions();

            // 1. Blocks Google banner ad traffic
            options.addArguments("--host-rules=MAP *googlesyndication.com 127.0.0.1, MAP *googleads.g.doubleclick.net 127.0.0.1");

            // 2. Blocks notification permission bars
            options.addArguments("--disable-notifications");

            // 3. Blocks password save prompts & breach warnings
            options.addArguments("--incognito");

            // 4. Prevents unexpected new window pops
            options.addArguments("--disable-popup-blocking");

            // Start maximized
            options.addArguments("--start-maximized");

            driver = new ChromeDriver(options);
        }
        if(environmentConfig.getBrowserName().equalsIgnoreCase("edge")){

            driver = new EdgeDriver();
        }
        if(environmentConfig.getBrowserName().equalsIgnoreCase("FireFox")){
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        System.out.println("opening url : "+ environmentConfig.getBaseUrl());
        driver.get(environmentConfig.getBaseUrl());

    }

    //if driver is private then declare this as getter
    //if driver is public then not required
    public static WebDriver getDriver(){
        return driver;
    }

    public static void tearDown(){
        if(driver != null){

            driver.quit();
            driver = null; // optional
        }
    }

}
