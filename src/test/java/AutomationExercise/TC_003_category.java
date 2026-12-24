package AutomationExercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class    TC_003_category {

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
//credentials
        WebElement username = driver.findElement(By.xpath("(//input[@name='email'])[1]"));
        username.sendKeys("amitkumar@mail.com");

        WebElement pass = driver.findElement(By.xpath("(//input[@name='password'])[1]"));
        pass.sendKeys("Test@12345");

        // 2. Click Login
        WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login']"));
        loginBtn.click();

        try{
            WebDriverWait shortwait = new WebDriverWait(driver, Duration.ofSeconds(5));

            shortwait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("aswift_2")));

            WebElement closeBtn = shortwait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Close']")));

            closeBtn.click();
            System.out.println("ad closed");
            driver.switchTo().defaultContent();

        }catch (Exception e){
            driver.switchTo().defaultContent();
            System.out.println("add never appears");
        }

        WebElement category_btn = driver.findElement(By.cssSelector("[href='#Men']"));
        category_btn.click();


        WebElement tshirt_link = driver.findElement(By.xpath("//a[text()='Tshirts ']"));
        tshirt_link.click();

        WebElement categoryHeading_lable = driver.findElement(By.xpath("//h2[@class='title text-center']"));
        categoryHeading_lable.click();
        System.out.println(categoryHeading_lable.getText());


    }

}
