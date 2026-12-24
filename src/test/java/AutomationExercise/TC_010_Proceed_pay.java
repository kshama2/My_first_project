package AutomationExercise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class TC_010_Proceed_pay {

    public static void main(String[] args) {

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

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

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


        //cart modulee
        WebElement viewcart_link = driver.findElement(By.xpath("//u[text()='View Cart']"));
        viewcart_link.click();

        //proceed button
        WebElement proceed_check_btn = driver.findElement(By.xpath("//a[text()='Proceed To Checkout']"));
        proceed_check_btn.click();

        //place order
        WebElement place_order_btn = driver.findElement(By.xpath("//a[text()='Place Order']"));
        place_order_btn.click();

        //card holder name  - payment page ----------
        WebElement nameOnCaard_input = driver.findElement(By.xpath("//input[@name='name_on_card']"));
        nameOnCaard_input.sendKeys("amit kumar");

        //card number
        WebElement card_number_input = driver.findElement(By.xpath("//input[@name='card_number']"));
        card_number_input.sendKeys("789456123012");

        //cvc number
        WebElement cvc_input = driver.findElement(By.xpath("//input[@name='cvc']"));
        cvc_input.sendKeys("c342");

        //expiry month
        WebElement month_card_input = driver.findElement(By.xpath("//input[@name='expiry_month']"));
        month_card_input.sendKeys("12");

        //expiry year
        WebElement year_ex = driver.findElement(By.xpath("//input[@name='expiry_year']"));
        year_ex.sendKeys("2028");

        //pay button
        WebElement pay_cfm_btn = driver.findElement(By.xpath("//button[@id='submit']"));
        pay_cfm_btn.click();


        //verify  -- last page
        WebElement verifyOrder = driver.findElement(By.xpath("//h2[@class='title text-center']"));
        System.out.println(verifyOrder.getText());


    }

}
