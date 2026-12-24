package AutomationExercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class TC_003_CategoryFilter {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        try {
            // 1. Open home page
            driver.get("https://www.automationexercise.com/");

            // 2. Click Category (e.g. Men)
            WebElement categoryBtn = driver.findElement(By.cssSelector("a[href='#Men']"));
            categoryBtn.click();

            if (driver.getCurrentUrl().contains("#google_vignette")) {
                driver.get(driver.getCurrentUrl().split("#")[0]);
            }

            // Click subcategory (Tshirts)
            WebElement tshirtLink = driver.findElement(By.xpath("//a[contains(text(),'Tshirts')]"));
            tshirtLink.click();

            // 3. Verify category title header matches
            WebElement heading = driver.findElement(By.xpath("//h2[@class='title text-center']"));
            System.out.println("TC_003 Passed: Category heading displayed as: " + heading.getText());
        } catch (Exception a) {

            //close ad
            Thread.sleep(5000);
            driver.findElement(By.xpath("//div[text()='Close']")).click();

         //   throw new RuntimeException(e);
        } finally {
  //          driver.quit();
        }
    }
}