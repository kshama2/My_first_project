package AutomationExercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class TC_004_search {

    public static void main(String[] args){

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

        WebDriver driver = new ChromeDriver(options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.automationexercise.com/login");

        WebElement username = driver.findElement(By.xpath("(//input[@name='email'])[1]"));
        username.sendKeys("amitkumar@mail.com");

        WebElement pass = driver.findElement(By.xpath("(//input[@name='password'])[1]"));
        pass.sendKeys("Test@12345");

        // 2. Click Login
        WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login']"));
        loginBtn.click();

        //product madule
        WebElement products_link = driver.findElement(By.cssSelector("[href='/products']"));
        products_link.click();


        WebElement search_input = driver.findElement(By.cssSelector("[name='search']"));
        search_input.sendKeys("T-Shirts");

        //Search product
        WebElement search_btn = driver.findElement(By.cssSelector("[id='submit_search']"));
        search_btn.click();


    }

}
