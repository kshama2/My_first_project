package AutomationExercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class TC_008_review {

    public static void main(String[] args) throws InterruptedException {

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


        //more detailed product
        WebElement viewProduct_link = driver.findElement(By.cssSelector("[href='/product_details/1']"));
        viewProduct_link.click();

        //obj of actions for scroll
        Actions act = new Actions(driver);


        //inputname element
        WebElement name_input = driver.findElement(By.cssSelector("#name"));


        //scroll till element
        act.scrollToElement(name_input);
        act.scrollByAmount(0,500);

        name_input.sendKeys("amit");
        Thread.sleep(5000);

        //input email element
        WebElement email_input = driver.findElement(By.cssSelector("#email"));
        email_input.sendKeys("amitkumar@mail.com");
        Thread.sleep(5000);

        //input textarea element
        WebElement reviewText_input = driver.findElement(By.cssSelector("#review"));
        reviewText_input.sendKeys("nice product - amitkumar@mail.com");
        Thread.sleep(5000);

//      submit button
        WebElement submitreview_btn = driver.findElement(By.cssSelector("#button-review"));
        submitreview_btn.click();


    }

    }
