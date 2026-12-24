package utility;

import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;

public class ScreenshortUtility {

    public static void captureScreenshot(WebDriver driver, String scenarioName) throws IOException {
//
//        TakesScreenshot t = (TakesScreenshot)driver;
//        File source = t.getScreenshotAs(OutputType.FILE);
//        File dest = new File("path/scenarioName.png");
//        FileUtils.copyFile(source, dest);

        try {

            TakesScreenshot t = (TakesScreenshot) driver;
            byte[] screenshot = t.getScreenshotAs(OutputType.BYTES);

            Allure.attachment(scenarioName + " - screenshot", "image/png",
                    new ByteArrayInputStream(screenshot), AttachmentOptions.withFileExtension(".png"));

            System.out.println("Screenshot attached to Allure Report for Scenarios " + scenarioName);
        } catch (Exception e) {
            System.err.println(" Failed to attach the Screenshot : " + e.getMessage());
        }
    }

}
