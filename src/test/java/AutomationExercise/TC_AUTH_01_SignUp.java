package AutomationExercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class TC_AUTH_01_SignUp {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        try {
            // 1. Open signup page
            driver.get("https://www.automationexercise.com/login");

            long timestamp = System.currentTimeMillis();
            String name = "User" + timestamp;
            String email = "user_" + timestamp + "@mail.com";

            // 2. Enter initial signup info
            driver.findElement(By.xpath("//input[@name='name']")).sendKeys(name);
            driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys(email);

            // 3. Click signup button
            driver.findElement(By.xpath("//button[text()='Signup']")).click();

            // 4 & 5. Fill full registration details
            driver.findElement(By.xpath("(//input[@name='title'])[1]")).click(); // Mr.
            driver.findElement(By.cssSelector("#password")).sendKeys("Test@12345");
            driver.findElement(By.cssSelector("#first_name")).sendKeys("Amit");
            driver.findElement(By.cssSelector("#last_name")).sendKeys("Kumar");
            driver.findElement(By.cssSelector("#address1")).sendKeys("123 Test Street");
            driver.findElement(By.cssSelector("#state")).sendKeys("Maharashtra");
            driver.findElement(By.cssSelector("#city")).sendKeys("Pune");
            driver.findElement(By.cssSelector("#zipcode")).sendKeys("411001");
            driver.findElement(By.cssSelector("#mobile_number")).sendKeys("9876543210");

            // 6. Click Create Account
            WebElement createBtn = driver.findElement(By.xpath("//button[text()='Create Account']"));
            createBtn.click();

            // 7. Verify URL & continue
            if (driver.getCurrentUrl().contains("account_created")) {
                System.out.println("TC_AUTH_01 Passed: Account created successfully.");
            }
        } finally {
      //      driver.quit();
        }
    }
}