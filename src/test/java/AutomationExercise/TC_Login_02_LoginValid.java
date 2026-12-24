package AutomationExercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class TC_Login_02_LoginValid {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        try {
            driver.get("https://www.automationexercise.com/login");

            // 1. Enter email and password
            WebElement emailInput = driver.findElement(By.xpath("(//input[@name='email'])[1]"));
            emailInput.sendKeys("amitkumar@mail.com");

            WebElement passInput = driver.findElement(By.xpath("(//input[@name='password'])[1]"));
            passInput.sendKeys("Test@12345");

            // 2. Click Login
            WebElement loginBtn = driver.findElement(By.xpath("//button[text()='Login']"));
            loginBtn.click();

            System.out.println("TC_Login_02 Executed: Submitted login credentials.");
        } finally {
    //        driver.quit();
        }
    }
}