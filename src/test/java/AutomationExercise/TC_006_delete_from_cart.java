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

public class TC_006_delete_from_cart {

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


        //add to cart
        WebElement addtocart_btn = driver.findElement(By.xpath("//a[@data-product-id='1']"));
        addtocart_btn.click();

        WebElement viewcart_link = driver.findElement(By.xpath("//u[text()='View Cart']"));
        viewcart_link.click();

        //verify
        WebElement verify_ = driver.findElement(By.cssSelector("#product-1"));
        System.out.println( verify_.getText());

        //delete from cart
        WebElement deleteCart = driver.findElement(By.xpath("//a[@class='cart_quantity_delete']"));
        deleteCart.click();

        System.out.println("------------------------------");
        //verify

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        boolean isdispl = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#product-1")));

        System.out.println("not displayed : "+ isdispl);

        //will not work bz single element limited works
      //  boolean notDisp = driver.findElement(By.cssSelector("#product-1")).isEmpty();
        boolean isGone = driver.findElements(By.cssSelector("#product-1")).isEmpty();


       // System.out.println( notDisp+"  --  "+ isGone);
        System.out.println( "  --  "+ isGone);



        // exception noSuchElemnt
//        Thread.sleep(3000);
//        verify_ = driver.findElement(By.cssSelector("#product-1"));
//        System.out.println( verify_.isDisplayed());

    }

}
